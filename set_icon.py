import os
import shutil

# Path gambar logo yang dibuat oleh AI
source_image = r"C:\Users\amar\.gemini\antigravity\brain\2ca4294e-5c5c-40e3-a5ea-917ec509de56\amar_ngaji_app_logo_1782640263864.png"
res_dir = r"c:\Users\amar\AndroidStudioProjects\NgajiaApp\app\src\main\res"

# Hapus XML adaptive icon (karena kita akan pakai PNG biasa)
anydpi_dir = os.path.join(res_dir, "mipmap-anydpi-v26")
if os.path.exists(anydpi_dir):
    xml1 = os.path.join(anydpi_dir, "ic_launcher.xml")
    xml2 = os.path.join(anydpi_dir, "ic_launcher_round.xml")
    if os.path.exists(xml1): os.remove(xml1)
    if os.path.exists(xml2): os.remove(xml2)

# Copy gambar ke semua mipmap folder
for dpi in ["mdpi", "hdpi", "xhdpi", "xxhdpi", "xxxhdpi"]:
    mipmap_dir = os.path.join(res_dir, f"mipmap-{dpi}")
    if not os.path.exists(mipmap_dir):
        os.makedirs(mipmap_dir)
    
    # Ganti ic_launcher.png dan ic_launcher_round.png
    dest1 = os.path.join(mipmap_dir, "ic_launcher.png")
    dest2 = os.path.join(mipmap_dir, "ic_launcher_round.png")
    
    shutil.copy2(source_image, dest1)
    shutil.copy2(source_image, dest2)
    print(f"Copied icon to {mipmap_dir}")

print("Selesai memasang logo aplikasi.")
