import os
import glob
import re

layout_dir = r"c:\Users\amar\AndroidStudioProjects\NgajiaApp\app\src\main\res\layout"

for filepath in glob.glob(os.path.join(layout_dir, "*.xml")):
    with open(filepath, 'r', encoding='utf-8') as f:
        content = f.read()
    
    original_content = content
    
    # Root backgrounds
    content = content.replace('android:background="@color/white"', 'android:background="@color/clay_bg_main"')
    
    # Text colors for standard textviews (green_dark to clay_text)
    content = content.replace('android:textColor="@color/green_dark"', 'android:textColor="@color/clay_text"')
    
    # Text colors for buttons
    content = content.replace('android:textColor="@color/white"', 'android:textColor="@color/clay_text"')
    content = content.replace('android:textColor="@color/black"', 'android:textColor="@color/clay_text"')
    
    # Change buttons to AppCompatButton
    content = content.replace('<com.google.android.material.button.MaterialButton', '<androidx.appcompat.widget.AppCompatButton')
    content = content.replace('</com.google.android.material.button.MaterialButton>', '</androidx.appcompat.widget.AppCompatButton>')
    
    # Replace background tints with clay backgrounds
    content = content.replace('app:backgroundTint="@color/green_dark"', 'android:background="@drawable/bg_clay_button_green"')
    content = content.replace('app:backgroundTint="@color/gold"', 'android:background="@drawable/bg_clay_button_yellow"')
    content = content.replace('app:backgroundTint="#D32F2F"', 'android:background="@drawable/bg_clay_button_red"')
    
    # Remove corner radius attrs
    content = re.sub(r'\s*app:cornerRadius="[0-9]+dp"', '', content)
    content = re.sub(r'\s*app:elevation="[0-9]+dp"', ' android:elevation="8dp"', content)
    
    # Make buttons bold, remove inset if any
    content = content.replace('android:textStyle="bold"', 'android:textStyle="bold" android:stateListAnimator="@null"')
    
    if content != original_content:
        with open(filepath, 'w', encoding='utf-8') as f:
            f.write(content)
        print(f"Updated {os.path.basename(filepath)}")

print("Done.")
