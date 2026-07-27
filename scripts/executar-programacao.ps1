$ErrorActionPreference = "Stop"

$ProjectRoot = [System.IO.Path]::GetFullPath((Join-Path $PSScriptRoot ".."))
& (Join-Path $PSScriptRoot "compilar.ps1")

$BuildDirectory = Join-Path $ProjectRoot "build"
$PathSeparator = [System.IO.Path]::PathSeparator
$Classpath = (Join-Path $BuildDirectory "quiz-framework.jar") + $PathSeparator +
    (Join-Path $BuildDirectory "programacao-classes")

& java -cp $Classpath quiz.aplicacao.programacao.Main

