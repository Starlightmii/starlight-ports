(function () {
  'use strict';

  var canvas = document.getElementById('glcanvas');
  if (!canvas) return;

  var gl = canvas.getContext('webgl') || canvas.getContext('experimental-webgl');
  if (!gl) {
    document.documentElement.setAttribute('data-glass-bg', 'fallback');
    return;
  }

  var pointerTarget = { x: 0.5, y: 0.5 };
  var pointerNow = { x: 0.5, y: 0.5 };

  function setPointer(clientX, clientY) {
    pointerTarget.x = clientX / window.innerWidth;
    pointerTarget.y = 1 - clientY / window.innerHeight;
  }

  window.addEventListener('pointermove', function (e) {
    setPointer(e.clientX, e.clientY);
  }, { passive: true });

  window.addEventListener('touchmove', function (e) {
    if (e.touches[0]) setPointer(e.touches[0].clientX, e.touches[0].clientY);
  }, { passive: true });

  var vsSource = `
    attribute vec2 a_position;
    void main() {
      gl_Position = vec4(a_position, 0.0, 1.0);
    }
  `;

  var fsSource = `
    precision mediump float;
    uniform float u_time;
    uniform vec2 u_resolution;
    uniform vec2 u_pointer;

    vec3 hue(float t) {
      return 0.5 + 0.5 * cos(6.28318 * (t + vec3(0.0, 0.33, 0.67)));
    }

    float blob(vec2 p, vec2 c, float tightness) {
      vec2 d = p - c;
      return 1.0 / (1.0 + tightness * dot(d, d));
    }

    void main() {
      vec2 uv = gl_FragCoord.xy / u_resolution.xy;
      float t = u_time;

      vec2 warp = vec2(
        sin(uv.y * 3.2 + t * 0.55) + 0.5 * sin(uv.y * 5.4 - t * 0.31),
        cos(uv.x * 3.0 - t * 0.48) + 0.5 * cos(uv.x * 4.8 + t * 0.27)
      ) * 0.045;
      vec2 p = uv + warp;

      float phase = t * 0.022;
      vec3 cool = hue(phase) * 0.05;
      vec3 warm = hue(phase + 0.08) * 0.062;

      vec3 color = mix(cool, warm, smoothstep(0.0, 1.0, p.x));

      vec2 driftA = vec2(0.28 + 0.16 * sin(t * 0.19), 0.32 + 0.12 * cos(t * 0.16));
      vec2 driftB = vec2(0.72 + 0.14 * cos(t * 0.21), 0.66 + 0.11 * sin(t * 0.18));
      color += hue(phase + 0.14) * blob(p, driftA, 5.0) * 0.018;
      color += hue(phase + 0.22) * blob(p, driftB, 6.0) * 0.014;

      float ripple = sin(p.x * 9.0 - t * 1.0 + sin(p.y * 4.5 + t * 0.4)) * 0.5 + 0.5;
      color += hue(phase + 0.1) * ripple * 0.005;

      float pointerGlow = blob(p, u_pointer, 9.0);
      color += hue(phase + 0.16) * pointerGlow * 0.012;

      color *= 0.86 + 0.14 * sin(t * 0.7);
      color += vec3(0.0, 0.012, 0.006);

      float vignette = 1.0 - 0.38 * length(uv - 0.5);
      color *= vignette;

      gl_FragColor = vec4(color, 1.0);
    }
  `;

  function createShader(type, source) {
    var shader = gl.createShader(type);
    gl.shaderSource(shader, source);
    gl.compileShader(shader);
    if (!gl.getShaderParameter(shader, gl.COMPILE_STATUS)) {
      gl.deleteShader(shader);
      return null;
    }
    return shader;
  }

  var vertexShader = createShader(gl.VERTEX_SHADER, vsSource);
  var fragmentShader = createShader(gl.FRAGMENT_SHADER, fsSource);
  if (!vertexShader || !fragmentShader) {
    document.documentElement.setAttribute('data-glass-bg', 'fallback');
    return;
  }

  var program = gl.createProgram();
  gl.attachShader(program, vertexShader);
  gl.attachShader(program, fragmentShader);
  gl.linkProgram(program);
  if (!gl.getProgramParameter(program, gl.LINK_STATUS)) {
    document.documentElement.setAttribute('data-glass-bg', 'fallback');
    return;
  }
  gl.useProgram(program);

  var positionBuffer = gl.createBuffer();
  gl.bindBuffer(gl.ARRAY_BUFFER, positionBuffer);
  gl.bufferData(gl.ARRAY_BUFFER, new Float32Array([-1, -1, 1, -1, -1, 1, 1, 1]), gl.STATIC_DRAW);

  var positionLocation = gl.getAttribLocation(program, 'a_position');
  gl.enableVertexAttribArray(positionLocation);
  gl.vertexAttribPointer(positionLocation, 2, gl.FLOAT, false, 0, 0);

  var timeLocation = gl.getUniformLocation(program, 'u_time');
  var resolutionLocation = gl.getUniformLocation(program, 'u_resolution');
  var pointerLocation = gl.getUniformLocation(program, 'u_pointer');

  function resize() {
    canvas.width = window.innerWidth;
    canvas.height = window.innerHeight;
    gl.viewport(0, 0, canvas.width, canvas.height);
    gl.uniform2f(resolutionLocation, canvas.width, canvas.height);
  }

  window.addEventListener('resize', resize, { passive: true });
  resize();

  var raf = null;

  function render(time) {
    pointerNow.x += (pointerTarget.x - pointerNow.x) * 0.06;
    pointerNow.y += (pointerTarget.y - pointerNow.y) * 0.06;
    gl.uniform1f(timeLocation, time * 0.001);
    gl.uniform2f(pointerLocation, pointerNow.x, pointerNow.y);
    gl.drawArrays(gl.TRIANGLE_STRIP, 0, 4);
    raf = requestAnimationFrame(render);
  }

  raf = requestAnimationFrame(render);

  document.addEventListener('visibilitychange', function () {
    if (document.hidden) {
      if (raf) cancelAnimationFrame(raf);
      raf = null;
    } else if (!raf) {
      raf = requestAnimationFrame(render);
    }
  });
})();
