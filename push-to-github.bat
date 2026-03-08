ter name="content">@echo off
cd /d "C:\Users\Lenovo\OneDrive\Desktop\Skill\Skill - 2"
git init
git config user.email "developer@example.com"
git config user.name "Developer"
git add .
git commit -m "Initial commit: Hibernate CRUD Operations for Retail Inventory System"
git remote add origin https://github.com/SuryaGanesh284/FSAD-Skill.git
git branch -M blackboxai/skill-2
git push -u origin blackboxai/skill-2
pause
