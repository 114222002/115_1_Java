# 放在 115_10_16\java-03 目錄後執行：powershell -ExecutionPolicy Bypass -File .\verify_week03.ps1　（跑完請刪除本檔，不要 Commit）
# 固定狀態與 AI 錯誤都在暫存副本執行，不會修改你的原始檔。
$utf8 = New-Object System.Text.UTF8Encoding $false
javac --release 21 -encoding UTF-8 -d out src/*.java
foreach ($c in @("0", "1`n1`n2", "2`n2`n2`n2`n2", "3`n9`n0")) {
    Write-Host ("===== 四條路線：輸入 " + ($c -replace "`n", "、") + " =====")
    $c | java -cp out RoverMission
}
$src = Get-Content -Raw -Encoding UTF8 "src\RoverMission.java"
$t = Join-Path $env:TEMP "rover3_test"
function Run-Variant($code, $inputText, $title) {
    Remove-Item $t -Recurse -Force -ErrorAction SilentlyContinue
    New-Item -ItemType Directory $t | Out-Null
    [System.IO.File]::WriteAllText("$t\RoverMission.java", $code, $utf8)
    javac --release 21 -encoding UTF-8 -d "$t\out" "$t\RoverMission.java"
    Write-Host "===== $title ====="
    $inputText | java -cp "$t\out" RoverMission
}
Run-Variant ($src.Replace("runMission(input, 20, 0)", "runMission(input, 5, 0)")) "1`n3`n0" "固定狀態 5／0，輸入 1、3、0"
Run-Variant ($src.Replace("runMission(input, 20, 0)", "runMission(input, 6, 0)")) "1" "固定狀態 6／0，輸入 1"
Run-Variant ($src.Replace("runMission(input, 20, 0)", "runMission(input, 2, 4)")) "2" "固定狀態 2／4，輸入 2"
$re = [regex]'(NOT_ENOUGH_ENERGY"\);\s*\}\s*)break;(\s*case 2:)'
$bug = $re.Replace($src, '$1$2', 1)
Run-Variant $bug "1`n1`n2" "AI 錯誤（移除 case 1 的 break），輸入 1、1、2"
Remove-Item $t -Recurse -Force -ErrorAction SilentlyContinue
