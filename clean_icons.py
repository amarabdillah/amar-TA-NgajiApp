import os
import glob

res_dir = r"c:\Users\amar\AndroidStudioProjects\NgajiaApp\app\src\main\res"

for mipmap_dir in glob.glob(os.path.join(res_dir, "mipmap-*")):
    for ext in ["webp", "xml"]:
        # Only delete webp if png exists, or just delete the default ones
        webp1 = os.path.join(mipmap_dir, f"ic_launcher.{ext}")
        webp2 = os.path.join(mipmap_dir, f"ic_launcher_round.{ext}")
        
        if os.path.exists(webp1) and ext == "webp":
            os.remove(webp1)
            print(f"Deleted {webp1}")
            
        if os.path.exists(webp2) and ext == "webp":
            os.remove(webp2)
            print(f"Deleted {webp2}")

print("Cleaned up old resources.")
