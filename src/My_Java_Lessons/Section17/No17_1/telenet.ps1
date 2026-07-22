# telnet.ps1 - Telnet 命令行示例
#
# Windows 默认未安装 telnet 客户端，需要先启用:
#   方式1: 设置 → 应用 → 可选功能 → 更多 Windows 功能 → 勾选"Telnet 客户端"
#   方式2 (管理员 PowerShell):
#     dism /online /Enable-Feature /FeatureName:TelnetClient
#
# 安装后在 cmd 或 PowerShell 中使用:
#   telnet <hostname or IP> <port>

# ═══════════════════════════════════════════════════════════
# Example 1: 连接 NIST 时间服务器（Daytime 协议，端口 13）
# ═══════════════════════════════════════════════════════════
# 在 cmd 中输入:
#   telnet time.nist.gov 13
#
# 服务器会返回当前 UTC 时间，例如:
#   61207 26-06-16 08:50:57 50 0 0 401.8 UTC(NIST) *
# 然后自动断开连接。


# ═══════════════════════════════════════════════════════════
# Example 2: 用 telnet 发送 HTTP 请求（最原始的方式）
# ═══════════════════════════════════════════════════════════
# 在 cmd 中输入:
#   telnet www.example.com 80
#
# 连接成功后，手动输入 HTTP 请求（注意最后要按两次回车）:
#   GET / HTTP/1.1
#   Host: www.example.com
#
#   （这里空一行，表示请求头结束）
#
# 你会收到完整的 HTTP 响应:
#   HTTP/1.1 200 OK
#   Content-Type: text/html
#   Content-Length: 1256
#   ...
#   <!doctype html>
#   <html>
#   <head><title>Example Domain</title>...</head>
#   ...


# ═══════════════════════════════════════════════════════════
# Example 3: 连接本节的 Echo 服务器
# ═══════════════════════════════════════════════════════════
# 先启动 Echo 服务器:
#   java -cp bin\My_Java_Lessons.Section17 My_Java_Lessons.Section17.EchoServer
#
# 然后在另一个终端中:
#   telnet localhost 17301
#
# 输入任意文本，服务器会回显 "Echo: ..."
# 输入 BYE 退出。


# ═══════════════════════════════════════════════════════════
# PowerShell 原生替代方案（无需安装 telnet）
# ═══════════════════════════════════════════════════════════

# --- 测试端口连通性（替代 telnet 的基本功能）---
Write-Host "`n[1] Test-NetConnection (port connectivity check)" -ForegroundColor Cyan
Test-NetConnection -ComputerName time.nist.gov -Port 13 -WarningAction SilentlyContinue |
    Select-Object ComputerName, RemotePort, TcpTestSucceeded |
    Format-Table -AutoSize

# --- 用 TcpClient 获取时间（等价于 telnet time.nist.gov 13）---
Write-Host "[2] Connect to NIST time server (equivalent to: telnet time.nist.gov 13)" -ForegroundColor Cyan
try {
    $client = New-Object System.Net.Sockets.TcpClient
    $client.SendTimeout = 5000
    $client.ReceiveTimeout = 5000
    $client.Connect("time.nist.gov", 13)
    $stream = $client.GetStream()
    $reader = New-Object System.IO.StreamReader($stream)
    $allLines = $reader.ReadToEnd().Trim()
    Write-Host "  NIST Time: $allLines" -ForegroundColor Green
    $reader.Close()
    $client.Close()
} catch {
    Write-Host "  [FAILED] $($_.Exception.Message)" -ForegroundColor Yellow
}

# --- 用 TcpClient 发送 HTTP 请求（等价于 telnet www.example.com 80）---
Write-Host "`n[3] Send raw HTTP request (equivalent to: telnet www.example.com 80)" -ForegroundColor Cyan
try {
    $client = New-Object System.Net.Sockets.TcpClient
    $client.SendTimeout = 10000
    $client.ReceiveTimeout = 10000
    $client.Connect("www.example.com", 80)
    $stream = $client.GetStream()

    # 发送 HTTP 请求
    $request = "GET / HTTP/1.1`r`nHost: www.example.com`r`nConnection: close`r`n`r`n"
    $writer = New-Object System.IO.StreamWriter($stream)
    $writer.Write($request)
    $writer.Flush()

    # 读取响应（前 10 行）
    $reader = New-Object System.IO.StreamReader($stream)
    Write-Host "  Response:" -ForegroundColor Green
    $lineCount = 0
    while (-not $reader.EndOfStream -and $lineCount -lt 10) {
        $line = $reader.ReadLine()
        Write-Host "    $line"
        $lineCount++
    }
    if (-not $reader.EndOfStream) { Write-Host "    ..." }
    $reader.Close()
    $client.Close()
} catch {
    Write-Host "  [FAILED] $($_.Exception.Message)" -ForegroundColor Yellow
}

# 教学提示：telnet 是学习网络协议最直观的工具
# 它能让你看到 TCP 连接的原始字节流，理解 HTTP/SMTP 等协议的底层工作原理
Write-Host "`n[Tip] telnet is the most intuitive tool for learning network protocols." -ForegroundColor DarkGray
Write-Host "  It shows raw TCP byte streams, helping you understand how HTTP/SMTP work at the wire level." -ForegroundColor DarkGray
