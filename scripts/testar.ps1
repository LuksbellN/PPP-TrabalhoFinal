$ErrorActionPreference = "Stop"

$ProjectRoot = [System.IO.Path]::GetFullPath((Join-Path $PSScriptRoot ".."))
& (Join-Path $PSScriptRoot "compilar.ps1")

$BuildDirectory = Join-Path $ProjectRoot "build"
$PathSeparator = [System.IO.Path]::PathSeparator
$Classpath = (Join-Path $BuildDirectory "quiz-framework.jar") + $PathSeparator +
    (Join-Path $BuildDirectory "testes-classes")

& java -ea -cp $Classpath quiz.framework.TestesFramework
if ($LASTEXITCODE -ne 0) {
    throw "Os testes do framework falharam."
}

& java -ea -cp $Classpath quiz.aplicacao.matematica.TesteExibicaoConsole
if ($LASTEXITCODE -ne 0) {
    throw "O teste da exibicao de console falhou."
}

Write-Host "Todos os testes passaram."
