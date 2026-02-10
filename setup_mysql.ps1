# =====================================================
# Student Management System - MySQL Setup Script
# PowerShell Version (Windows)
# =====================================================

Write-Host "========================================" -ForegroundColor Cyan
Write-Host "MySQL Database Setup Script (PowerShell)" -ForegroundColor Cyan
Write-Host "========================================" -ForegroundColor Cyan
Write-Host ""

# Check if running as administrator
$isAdmin = ([Security.Principal.WindowsPrincipal] [Security.Principal.WindowsIdentity]::GetCurrent()).IsInRole([Security.Principal.WindowsBuiltInRole] "Administrator")

# Step 1: Create directory structure
Write-Host "[STEP 1] Creating directory structure..." -ForegroundColor Yellow
$libDir = "WebContent\WEB-INF\lib"
if (-not (Test-Path $libDir)) {
    New-Item -ItemType Directory -Path $libDir | Out-Null
    Write-Host "✓ Created directory: $libDir" -ForegroundColor Green
} else {
    Write-Host "✓ Directory already exists: $libDir" -ForegroundColor Green
}

Write-Host ""

# Step 2: Check for MySQL JDBC Driver
Write-Host "[STEP 2] Checking MySQL JDBC Driver..." -ForegroundColor Yellow
$jarExists = Test-Path "$libDir\mysql-connector-java-8.0.33.jar"
if ($jarExists) {
    Write-Host "✓ MySQL JDBC driver found" -ForegroundColor Green
} else {
    Write-Host "✗ MySQL JDBC driver NOT found" -ForegroundColor Red
    Write-Host ""
    Write-Host "You need to download the MySQL JDBC driver:" -ForegroundColor Yellow
    Write-Host "Option 1: Download from https://dev.mysql.com/downloads/connector/j/" -ForegroundColor White
    Write-Host "Option 2: Run this command to download:" -ForegroundColor White
    Write-Host ""
    Write-Host "  `$url = 'https://dev.mysql.com/get/Downloads/Connector-J/mysql-connector-java-8.0.33.jar'" -ForegroundColor Cyan
    Write-Host "  `$output = '$libDir\mysql-connector-java-8.0.33.jar'" -ForegroundColor Cyan
    Write-Host "  (New-Object System.Net.WebClient).DownloadFile(`$url, `$output)" -ForegroundColor Cyan
    Write-Host ""
}

Write-Host ""

# Step 3: Test MySQL Connection
Write-Host "[STEP 3] Testing MySQL Connection..." -ForegroundColor Yellow
try {
    $mysqlCmd = "mysql -u root -e 'SELECT 1'" 
    $result = Invoke-Expression $mysqlCmd 2>$null
    if ($?) {
        Write-Host "✓ MySQL is accessible" -ForegroundColor Green
        $mysqlAvailable = $true
    } else {
        Write-Host "✗ MySQL connection failed" -ForegroundColor Red
        $mysqlAvailable = $false
    }
} catch {
    Write-Host "✗ MySQL not found or not running" -ForegroundColor Red
    Write-Host "  Make sure MySQL is running: net start MySQL80" -ForegroundColor Yellow
    $mysqlAvailable = $false
}

Write-Host ""

# Step 4: Check Database
if ($mysqlAvailable) {
    Write-Host "[STEP 4] Checking Database..." -ForegroundColor Yellow
    try {
        $dbCheck = "mysql -u root -e 'USE attendance_db; SHOW TABLES;'" 
        $result = Invoke-Expression $dbCheck 2>$null
        if ($?) {
            Write-Host "✓ Database 'attendance_db' exists" -ForegroundColor Green
        } else {
            Write-Host "✗ Database 'attendance_db' not found" -ForegroundColor Yellow
            
            # Try to create database
            $createDb = Read-Host "Create database now? (Y/N)"
            if ($createDb -eq "Y" -or $createDb -eq "y") {
                Write-Host "Creating database..." -ForegroundColor Yellow
                $schemaPath = Resolve-Path "database\schema.sql"
                $cmd = "mysql -u root < $schemaPath"
                Invoke-Expression $cmd
                if ($?) {
                    Write-Host "✓ Database created successfully" -ForegroundColor Green
                } else {
                    Write-Host "✗ Error creating database" -ForegroundColor Red
                }
            }
        }
    } catch {
        Write-Host "✗ Error checking database" -ForegroundColor Red
    }
}

Write-Host ""

# Step 5: Compile Project
Write-Host "[STEP 5] Compiling Project..." -ForegroundColor Yellow
$compile = Read-Host "Compile project now? (Y/N)"
if ($compile -eq "Y" -or $compile -eq "y") {
    Write-Host "Running compile.bat..." -ForegroundColor Yellow
    & ".\compile.bat"
    if ($?) {
        Write-Host "✓ Compilation successful" -ForegroundColor Green
    } else {
        Write-Host "✗ Compilation failed" -ForegroundColor Red
    }
} else {
    Write-Host "⊘ Compilation skipped" -ForegroundColor Gray
}

Write-Host ""

# Summary
Write-Host "========================================" -ForegroundColor Cyan
Write-Host "Setup Summary" -ForegroundColor Cyan
Write-Host "========================================" -ForegroundColor Cyan
Write-Host ""
Write-Host "Checklist:" -ForegroundColor Yellow
Write-Host "  ☐ MySQL JDBC driver in WebContent/WEB-INF/lib/" -ForegroundColor White
Write-Host "    📥 Download from: https://dev.mysql.com/downloads/connector/j/" -ForegroundColor Gray
Write-Host "  ☐ MySQL server running" -ForegroundColor White
Write-Host "    ▶ Command: net start MySQL80" -ForegroundColor Gray
Write-Host "  ☐ Database created (attendance_db)" -ForegroundColor White
Write-Host "  ☐ Project compiled" -ForegroundColor White
Write-Host "  ☐ Deployed to Tomcat" -ForegroundColor White
Write-Host ""
Write-Host "Next Steps:" -ForegroundColor Yellow
Write-Host "1. Download MySQL JDBC driver if not done" -ForegroundColor White
Write-Host "2. Start Tomcat" -ForegroundColor White
Write-Host "3. Access: http://localhost:8080/Student_management/" -ForegroundColor White
Write-Host ""
Write-Host "Default Admin Credentials:" -ForegroundColor Yellow
Write-Host "  Email: admin@studentmgmt.com" -ForegroundColor Cyan
Write-Host "  Password: admin123" -ForegroundColor Cyan
Write-Host ""

# Optional: Test connection
Write-Host "========================================" -ForegroundColor Cyan
$testConn = Read-Host "Test database connection? (Y/N)"
if ($testConn -eq "Y" -or $testConn -eq "y") {
    Write-Host ""
    Write-Host "Compiling and running connection test..." -ForegroundColor Yellow
    Write-Host ""
    
    # Compile test class
    $jarPath = "WebContent\WEB-INF\lib\mysql-connector-java-8.0.33.jar"
    $srcPath = "src\main\java"
    $buildPath = "build\classes"
    
    if (-not (Test-Path $buildPath)) {
        New-Item -ItemType Directory -Path $buildPath | Out-Null
    }
    
    Write-Host "Compiling DBConnectionTest..." -ForegroundColor Gray
    javac -cp "$jarPath;." -d $buildPath "$srcPath\com\attendance\util\DBConnectionTest.java" 2>$null
    
    if ($?) {
        Write-Host "Running connection test..." -ForegroundColor Gray
        java -cp "$buildPath;$jarPath" com.attendance.util.DBConnectionTest
    } else {
        Write-Host "Could not compile test class. Please compile manually with compile.bat" -ForegroundColor Yellow
    }
}

Write-Host ""
Write-Host "Setup Complete!" -ForegroundColor Green
Write-Host ""
pause
