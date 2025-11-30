# Скрипт для настройки IntelliJ IDEA проекта для работы с Lombok
# Запустите этот скрипт в PowerShell: .\setup-idea.ps1

Write-Host "Настройка IntelliJ IDEA для работы с Lombok..." -ForegroundColor Green

$ideaConfigPath = ".idea"
$compilerXmlPath = "$ideaConfigPath\compiler.xml"

# Проверяем наличие папки .idea
if (-not (Test-Path $ideaConfigPath)) {
    Write-Host "Создаю папку .idea..." -ForegroundColor Yellow
    New-Item -ItemType Directory -Path $ideaConfigPath -Force | Out-Null
}

# Создаем compiler.xml с настройками для Lombok
Write-Host "Создаю compiler.xml с настройками annotation processing..." -ForegroundColor Yellow

$compilerXml = @"
<?xml version="1.0" encoding="UTF-8"?>
<project version="4">
  <component name="CompilerConfiguration">
    <annotationProcessing>
      <profile name="Gradle Imported" enabled="true">
        <outputRelativeToContentRoot value="true" />
      </profile>
      <profile default="true" name="Default" enabled="true">
        <outputRelativeToContentRoot value="true" />
      </profile>
    </annotationProcessing>
  </component>
</project>
"@

Set-Content -Path $compilerXmlPath -Value $compilerXml -Encoding UTF8

Write-Host "✓ compiler.xml создан" -ForegroundColor Green

# Проверяем misc.xml
$miscXmlPath = "$ideaConfigPath\misc.xml"
if (Test-Path $miscXmlPath) {
    Write-Host "✓ misc.xml найден" -ForegroundColor Green
} else {
    Write-Host "Создаю misc.xml..." -ForegroundColor Yellow
    $miscXml = @"
<?xml version="1.0" encoding="UTF-8"?>
<project version="4">
  <component name="ProjectRootManager" version="2" languageLevel="JDK_17" default="true" project-jdk-name="17" project-jdk-type="JavaSDK">
    <output url="file://`$PROJECT_DIR`$/out" />
  </component>
</project>
"@
    Set-Content -Path $miscXmlPath -Value $miscXml -Encoding UTF8
    Write-Host "✓ misc.xml создан" -ForegroundColor Green
}

Write-Host "`n=== Инструкции ===" -ForegroundColor Cyan
Write-Host "1. Откройте IntelliJ IDEA" -ForegroundColor White
Write-Host "2. File → Settings → Plugins" -ForegroundColor White
Write-Host "3. Найдите 'Lombok' в Marketplace и установите" -ForegroundColor White
Write-Host "4. File → Settings → Build, Execution, Deployment → Compiler → Annotation Processors" -ForegroundColor White
Write-Host "5. Включите 'Enable annotation processing'" -ForegroundColor White
Write-Host "6. В правой панели откройте 'Gradle' и нажмите Reload Gradle Project" -ForegroundColor White
Write-Host "7. Build → Rebuild Project" -ForegroundColor White
Write-Host "`nГотово! После выполнения этих шагов Lombok должен работать." -ForegroundColor Green




