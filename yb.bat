@echo off
rem Windows entry point for yb, so it runs as `yb push full` instead of
rem `python yb push full`. The real script is the extensionless `yb` next to this
rem file; keep the two in sync. Everything runs from the repo root so `yb` works
rem from any working directory once this folder is on PATH.
setlocal
pushd "%~dp0"
where py >nul 2>nul
if %errorlevel%==0 (
    py -3 yb %*
) else (
    python yb %*
)
set YB_EXIT=%errorlevel%
popd
exit /b %YB_EXIT%