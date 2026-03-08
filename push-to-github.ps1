# GitHub Push Script
cd "C:\Users\Lenovo\OneDrive\Desktop\Skill\Skill - 2"

# Initialize git if not already done
if (!(Test-Path ".git")) {
    git init
}

# Configure git (replace with your details)
git config user.email "developer@example.com"
git config user.name "Developer"

# Add all files
git add .

# Commit
git commit -m "Initial commit: Hibernate CRUD Operations for Retail Inventory System

- Product entity with AUTO ID generation
- ProductIdentity entity with IDENTITY ID generation
- ProductSequence entity with SEQUENCE ID generation
- ProductDAO with complete CRUD operations
- HibernateUtil configuration
- Main application demonstrating CRUD operations
- ID Generation strategies demo"

# Add remote origin
git remote add origin https://github.com/SuryaGanesh284/FSAD-Skill.git

# Push to GitHub (create branch skill-2)
git branch -M blackboxai/skill-2
git push -u origin blackboxai/skill-2

Write-Host "Push completed!"
