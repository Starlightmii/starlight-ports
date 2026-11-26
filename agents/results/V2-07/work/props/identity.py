import re, hashlib, json, sys
from pathlib import Path

changes = []

def edit(name, fn):
    p = Path(name)
    src = p.read_text()
    out = fn(src)
    if out != src:
        p.write_text(out)
    changes.append((name, hashlib.sha256(src.encode()).hexdigest(), hashlib.sha256(out.encode()).hexdigest()))

def repl(src, old, new, count=None):
    n = src.count(old)
    if n == 0:
        print(f"WARN not found: {old!r}")
        return src
    return src.replace(old, new) if count is None else src.replace(old, new, count)

# --- my_manifest ---
def f_manifest(s):
    s = repl(s, 'ro.product.vendor.brand=OnePlus', 'ro.product.vendor.brand=Redmi')
    s = repl(s, 'ro.product.bootimage.brand=OnePlus', 'ro.product.bootimage.brand=Redmi')
    s = repl(s, 'ro.product.odm.brand=OnePlus', 'ro.product.odm.brand=Redmi')
    s = repl(s, 'ro.product.manufacturer=OnePlus', 'ro.product.manufacturer=Xiaomi')
    s = repl(s, 'ro.product.vendor.manufacturer=OnePlus', 'ro.product.vendor.manufacturer=Xiaomi')
    s = repl(s, 'ro.product.odm.manufacturer=OnePlus', 'ro.product.odm.manufacturer=Xiaomi')
    s = repl(s, 'ro.product.bootimage.manufacturer=OnePlus', 'ro.product.bootimage.manufacturer=Xiaomi')
    s = s.replace('OnePlus/CPH2747/OP611FL1:17/', 'Redmi/sweetin/sweetin:17/')
    s = s.replace('CPH2747', 'sweetin')
    s = s.replace('OP611FL1', 'sweetin')
    # model fields (CPH2747 already became sweetin, fix the model-bearing ones)
    s = repl(s, 'ro.product.bootimage.model=sweetin', 'ro.product.bootimage.model=M2101K6I')
    s = repl(s, 'ro.product.odm.model=sweetin', 'ro.product.odm.model=M2101K6I')
    s = repl(s, 'ro.product.vendor.model=sweetin', 'ro.product.vendor.model=M2101K6I')
    s = repl(s, 'ro.product.model=sweetin', 'ro.product.model=M2101K6I')
    s = s.replace('ro.vendor.oplus.market.name=Redmi', 'ro.vendor.oplus.market.name=Redmi Note 10 Pro Max', 1) if 'ro.vendor.oplus.market.name=Redmi\n' in s else s
    s = s.replace('ro.vendor.oplus.market.name=OnePlus 15', 'ro.vendor.oplus.market.name=Redmi Note 10 Pro Max')
    s = s.replace('ro.vendor.oplus.market.name=CPH2747', 'ro.vendor.oplus.market.name=Redmi Note 10 Pro Max')
    s = repl(s, 'ro.build.display.id.show=sweetin_17.0.1.201(EX01)', 'ro.build.display.id.show=CP2A.260605.016 Starlight 1.0')
    s = repl(s, 'ro.build.display.id=sweetin_17.0.1.201(EX01)', 'ro.build.display.id=CP2A.260605.016 Starlight 1.0')
    s = repl(s, 'ro.build.display.full_id=sweetinGDPR', 'ro.build.display.full_id=sweetinGDPR')
    s = repl(s, 'ro.oplus.image.my_preload.type=GDPR_24863_OnePlus_ROW_NA', 'ro.oplus.image.my_preload.type=GDPR_24863_Starlight_ROW_NA')
    s = repl(s, 'ro.oplus.image.my_stock.type=GDPR_OnePlus', 'ro.oplus.image.my_stock.type=GDPR_Starlight')
    if 'ro.starlight.version=' not in s:
        s = repl(s, 'ro.build.id=CP2A.260605.016', 'ro.build.id=CP2A.260605.016\nro.starlight.version=1.0\nro.starlight.build=Starlight 1.0')
    return s
edit('system_my_manifest_build.prop', f_manifest)

# --- my_product ---
def f_myproduct(s):
    s = repl(s, 'ro.com.google.clientidbase=android-oneplus', 'ro.com.google.clientidbase=android-xiaomi')
    s = s.replace('android-oneplus-terr1-rso3', 'android-xiaomi-terr1-rso3')
    s = s.replace('android-oneplus-deo3', 'android-xiaomi-deo3')
    s = repl(s, 'ro.com.google.lens.oem_image_package=com.oneplus.gallery', 'ro.com.google.lens.oem_image_package=com.oplus.gallery')
    s = repl(s, 'ms-android-oneplus-terr1-rwo3', 'ms-android-xiaomi-terr1-rwo3')
    s = repl(s, 'persist.sys.oplus.region=US\n', '')
    s = repl(s, 'persist.sys.timezone=America/New_York\n', '')
    s = s.replace('CPH2745', 'sweetin')
    return s
edit('system_my_product_build.prop', f_myproduct)

# --- my_stock ---
def f_mystock(s):
    s = repl(s, 'ro.oplus.image.my_stock.type=GDPR_OnePlus', 'ro.oplus.image.my_stock.type=GDPR_Starlight')
    return s
edit('system_my_stock_build.prop', f_mystock)

# --- odm ---
def f_odm(s):
    s = repl(s, 'ro.build.device_family=OPSM8850', 'ro.build.device_family=OPSM7150')
    s = repl(s, 'ro.product.oplus.cpuinfo=SM8850', 'ro.product.oplus.cpuinfo=SM7150')
    s = repl(s, 'ro.vendor.product.oem=CPH2745', 'ro.vendor.product.oem=M2101K6I')
    s = repl(s, 'ro.vendor.product.device.oem=OP611F', 'ro.vendor.product.device.oem=sweetin')
    s = repl(s, 'ro.vendor.oplus.market.name=CPH2745', 'ro.vendor.oplus.market.name=Redmi Note 10 Pro Max')
    s = repl(s, 'ro.product.manufacturer=OnePlus', 'ro.product.manufacturer=Xiaomi')
    s = repl(s, 'ro.product.brand=OnePlus', 'ro.product.brand=Redmi')
    s = repl(s, 'ro.build.display.id=CPH2745_11_A.01', 'ro.build.display.id=sweetin_11_A.01')
    s = repl(s, 'ro.build.display.full_id=CPH2745_11_A.01_261029', 'ro.build.display.full_id=sweetin_11_A.01_261029')
    return s
edit('odm_build.prop', f_odm)

# --- system/system ---
def f_sys(s):
    s = repl(s, 'ro.product.system.brand=oplus', 'ro.product.system.brand=Redmi')
    s = repl(s, 'ro.product.system.device=ossi', 'ro.product.system.device=sweetin')
    s = repl(s, 'ro.product.system.manufacturer=oplus', 'ro.product.system.manufacturer=Xiaomi')
    s = repl(s, 'ro.product.system.model=ossi', 'ro.product.system.model=M2101K6I')
    s = repl(s, 'ro.product.system.name=ossi', 'ro.product.system.name=sweetin')
    s = s.replace('oplus/ossi/ossi:17/', 'Redmi/sweetin/sweetin:17/')
    return s
edit('system_system_build.prop', f_sys)

# --- system_ext ---
def f_sysext(s):
    s = repl(s, 'ro.product.system_ext.brand=oplus', 'ro.product.system_ext.brand=Redmi')
    s = repl(s, 'ro.product.system_ext.device=ossi', 'ro.product.system_ext.device=sweetin')
    s = repl(s, 'ro.product.system_ext.manufacturer=oplus', 'ro.product.system_ext.manufacturer=Xiaomi')
    s = repl(s, 'ro.product.system_ext.model=ossi', 'ro.product.system_ext.model=M2101K6I')
    s = repl(s, 'ro.product.system_ext.name=ossi', 'ro.product.system_ext.name=sweetin')
    s = s.replace('oplus/ossi/ossi:17/', 'Redmi/sweetin/sweetin:17/')
    s = repl(s, 'ro.oplus.image.system_ext.area=gdpr', 'ro.oplus.image.system_ext.area=exp')
    return s
edit('system_ext_etc_build.prop', f_sysext)

# --- product ---
def f_product(s):
    s = repl(s, 'ro.product.product.brand=oplus', 'ro.product.product.brand=Redmi')
    s = repl(s, 'ro.product.product.device=ossi', 'ro.product.product.device=sweetin')
    s = repl(s, 'ro.product.product.manufacturer=oplus', 'ro.product.product.manufacturer=Xiaomi')
    s = repl(s, 'ro.product.product.model=ossi', 'ro.product.product.model=M2101K6I')
    s = repl(s, 'ro.product.product.name=ossi', 'ro.product.product.name=sweetin')
    s = s.replace('oplus/ossi/ossi:17/', 'Redmi/sweetin/sweetin:17/')
    return s
edit('product_etc_build.prop', f_product)

# --- system_dlkm ---
def f_dlkm(s):
    s = repl(s, 'ro.product.system_dlkm.brand=oplus', 'ro.product.system_dlkm.brand=Redmi')
    s = repl(s, 'ro.product.system_dlkm.device=ossi', 'ro.product.system_dlkm.device=sweetin')
    s = repl(s, 'ro.product.system_dlkm.manufacturer=oplus', 'ro.product.system_dlkm.manufacturer=Xiaomi')
    s = repl(s, 'ro.product.system_dlkm.model=ossi', 'ro.product.system_dlkm.model=M2101K6I')
    s = repl(s, 'ro.product.system_dlkm.name=ossi', 'ro.product.system_dlkm.name=sweetin')
    s = s.replace('oplus/ossi/ossi:17/', 'Redmi/sweetin/sweetin:17/')
    return s
edit('system_system_system_dlkm_etc_build.prop', f_dlkm)

# --- regulatory XML ---
def f_reg(s):
    s = repl(s, 'MODEL_CPH2745', 'MODEL_M2101K6I')
    return s
edit('system_my_product_etc_extension_regulatory_info_config_product.xml', f_reg)

# --- RU workspace OnePlus folder title ---
def f_ws(s):
    s = repl(s, 'launcher:folderTitle="OnePlus"', 'launcher:folderTitle="Starlight"')
    return s
edit('system_my_product_cust_RU_etc_launcher_default_workspace.xml', f_ws)

# --- Settings SoC table ---
def f_cpu(s):
    s = s.replace('model_name="SM8850_V_Series"', 'model_name="SM7150_V_Series"')
    s = s.replace('model_name="SM8850"', 'model_name="SM7150"')
    s = s.replace('name_cn="第五代骁龙®8至尊版移动平台V Series (SM8850-1-AB)"', 'name_cn="骁龙® 732G 移动平台"')
    s = s.replace('name_en="Snapdragon® 8 Elite Gen 5 Mobile Platform V Series (SM8850-1-AB)"', 'name_en="Snapdragon® 732G Mobile Platform"')
    s = s.replace('name_cn="第五代骁龙®8至尊版移动平台"', 'name_cn="骁龙® 732G 移动平台"')
    s = s.replace('name_en="Snapdragon® 8 Elite Gen 5 Mobile Platform"', 'name_en="Snapdragon® 732G Mobile Platform"')
    return s
edit('system_my_stock_etc_extension_config_processor_com.android.settings.xml', f_cpu)

print(json.dumps(changes, indent=1))
