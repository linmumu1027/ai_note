# 将 ai_note 项目上传到 GitHub 的说明

目标仓库：https://github.com/linmumu1027

---

## 方式一：使用脚本（推荐，需先安装 Git）

### 1. 安装 Git

若尚未安装，请下载并安装：[Git for Windows](https://git-scm.com/download/win)

安装时可保持默认选项，安装完成后**重启 Cursor** 以使终端识别 Git。

### 2. 在 GitHub 上创建仓库

1. 打开 https://github.com/new  
2. 填写 **Repository name**：`ai_note`（或自定义名称）  
3. 选择 **Public**  
4. **不要**勾选 "Add a README file"（保持空仓库）  
5. 点击 **Create repository**

### 3. 运行上传脚本

在 Cursor 终端中执行（`Ctrl + `` 打开终端）：

```powershell
cd "e:\IntelliJ IDEA 2025.3.4\project\ai_note"
.\upload-to-github.ps1
```

若提示执行策略限制，可先运行：

```powershell
Set-ExecutionPolicy -Scope CurrentUser -ExecutionPolicy RemoteSigned
```

### 4. 首次推送时的认证

- **HTTPS**：会提示输入 GitHub 用户名和 **Personal Access Token**（不是登录密码）  
  - 创建 Token：GitHub → Settings → Developer settings → Personal access tokens → Generate new token  
  - 勾选 `repo` 权限  
- **SSH**：若已配置 SSH 密钥，可将脚本中的 `https://github.com/...` 改为 `git@github.com:linmumu1027/ai_note.git`

---

## 方式二：使用 GitHub 网页直接上传

若暂时不想安装 Git：

1. 在 https://github.com/new 创建新仓库，名称填 `ai_note`  
2. 创建完成后，点击 **"uploading an existing file"**  
3. 将项目文件夹中的文件拖入页面（注意：不要上传 `target`、`.idea` 等生成目录）  
4. 填写提交说明后点击 **Commit changes**

**注意**：网页上传有文件数量限制，项目较大时建议使用 Git。

---

## 方式三：使用 GitHub Desktop

1. 下载 [GitHub Desktop](https://desktop.github.com/)  
2. 登录你的 GitHub 账号  
3. File → Add local repository，选择项目文件夹  
4. 若提示 "This directory does not appear to be a Git repository"，选择 "Create a repository"  
5. 填写仓库信息后点击 Publish repository
