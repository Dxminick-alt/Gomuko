#!/bin/bash

# Go-Moku Game Deployment Script
echo "Starting Go-Moku Game deployment to GitHub..."

# Check if we're in a git repository
if [ ! -d ".git" ]; then
    echo "Initializing Git repository..."
    git init
fi

# Add all files
echo "Adding files to repository..."
git add .

# Commit changes
echo "Committing changes..."
git commit -m "Deploy Go-Moku Game Project: Complete implementation with Maven, JUnit tests, SQLite database, and command-line interface"

# Add remote origin (replace with your actual GitHub username)
echo "Setting up remote repository..."
git remote add origin https://github.com/Dxminick-alt/Gomoku-Project.git

# Create main branch and push
echo "Pushing to GitHub..."
git branch -M main
git push -u origin main

echo "Deployment complete! Check your GitHub repository."