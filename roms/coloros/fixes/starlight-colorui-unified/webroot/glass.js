(function () {
  'use strict';
  window.StarlightGlass = {
    init: function () { return Promise.resolve('liquid'); },
    setPref: function () { return Promise.resolve('liquid'); },
    reset: function () { return Promise.resolve('liquid'); },
    getPref: function () { return document.documentElement.getAttribute('data-glass') || 'liquid'; }
  };
})();
