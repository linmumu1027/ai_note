# 将 ai_note 项目上传到 GitHub 的脚本
# 使用前请确保：1. 已安装 Git  2. 已在 GitHub 创建空仓库 ai_note（或修改下方仓库名）

$repoName = "ai_note"
$githubUser = "linmumu1027"
$remoteUrl = "https://github.com/$githubUser/$repoName.git"

Write-Host "=== 上传项目到 GitHub ===" -ForegroundColor Cyan
Write-Host "仓库地址: $remoteUrl" -ForegroundColor Gray
Write-Host ""

# 检查 Git 是否可用
try {
    $gitVersion = git --version
    Write-Host "Git 版本: $gitVersion" -ForegroundColor Green
} catch {
    Write-Host "错误: 未检测到 Git。请先安装 Git for Windows: https://git-scm.com/download/win" -ForegroundColor Red
    exit 1
}

Set-Location $PSScriptRoot

# 初始化 Git 仓库（如尚未初始化）
if (-not (Test-Path ".git")) {
    Write-Host "初始化 Git 仓库..." -ForegroundColor Yellow
    git init
}

# 添加远程仓库
Write-Host "配置远程仓库..." -ForegroundColor Yellow
git remote remove origin 2>$null
git remote add origin $remoteUrl

# 添加所有文件
Write-Host "添加文件..." -ForegroundColor Yellow
git add .

# 提交
Write-Host "提交更改..." -ForegroundColor Yellow
git commit -m "Initial commit: ai_note project" 2>$null
if ($LASTEXITCODE -ne 0) {
    # 可能没有新文件需要提交
    git status
}

# 推送（首次推送需设置上游分支）
Write-Host "推送到 GitHub..." -ForegroundColor Yellow
git branch -M main
git push -u origin main

if ($LASTEXITCODE -eq 0) {
    Write-Host ""
    Write-Host "✓ 上传成功！" -ForegroundColor Green
    Write-Host "访问: https://github.com/$githubUser/$repoName" -ForegroundColor Cyan
} else {
    Write-Host ""
    Write-Host "推送失败。请检查：" -ForegroundColor Red
    Write-Host "1. 是否已在 GitHub 创建仓库 $repoName" -ForegroundColor Yellow
    Write-Host "2. 是否已登录 GitHub（运行: git config --global credential.helper store）" -ForegroundColor Yellow
    Write-Host "3. 如需 HTTPS 认证，会提示输入用户名和 Personal Access Token（非密码）" -ForegroundColor Yellow
}
