import os
import sys

# Base path
base_path = r"c:\Users\HP\IdeaProjects\demoDrools\src\main"

# Create directories
dirs = [
    r"java\com\demo\commission\config",
    r"java\com\demo\commission\controller",
    r"java\com\demo\commission\domain",
    r"java\com\demo\commission\dto",
    r"java\com\demo\commission\mock",
    r"java\com\demo\commission\service",
    r"resources\META-INF",
    r"resources\rules"
]

for dir_path in dirs:
    full_path = os.path.join(base_path, dir_path)
    os.makedirs(full_path, exist_ok=True)
    print(f"Created: {full_path}")

print("\n✓ All directories created!")
