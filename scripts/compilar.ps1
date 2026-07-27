$ErrorActionPreference = "Stop"

$ProjectRoot = [System.IO.Path]::GetFullPath((Join-Path $PSScriptRoot ".."))
$BuildDirectory = [System.IO.Path]::GetFullPath((Join-Path $ProjectRoot "build"))
$ExpectedBuildDirectory = [System.IO.Path]::GetFullPath((Join-Path $ProjectRoot "build"))

if (Test-Path -LiteralPath $BuildDirectory) {
    $ExistingBuildDirectory = (Resolve-Path -LiteralPath $BuildDirectory).Path
    if ($ExistingBuildDirectory -ne $ExpectedBuildDirectory) {
        throw "Diretorio de build inesperado: $ExistingBuildDirectory"
    }
    Remove-Item -LiteralPath $ExistingBuildDirectory -Recurse -Force
}

$FrameworkOutput = Join-Path $BuildDirectory "framework-classes"
$ProgramacaoOutput = Join-Path $BuildDirectory "programacao-classes"
$MatematicaOutput = Join-Path $BuildDirectory "matematica-classes"
$TestesOutput = Join-Path $BuildDirectory "testes-classes"
$FrameworkJar = Join-Path $BuildDirectory "quiz-framework.jar"

@($FrameworkOutput, $ProgramacaoOutput, $MatematicaOutput, $TestesOutput) |
    ForEach-Object { New-Item -ItemType Directory -Path $_ -Force | Out-Null }

$FrameworkSources = @(Get-ChildItem -LiteralPath (Join-Path $ProjectRoot "framework\src") -Recurse -Filter "*.java")
if ($FrameworkSources.Count -eq 0) {
    throw "Nenhum arquivo do framework foi encontrado."
}

& javac --release 17 -encoding UTF-8 -d $FrameworkOutput $FrameworkSources.FullName
if ($LASTEXITCODE -ne 0) {
    throw "Falha ao compilar o framework."
}

$ProgramacaoSources = @(Get-ChildItem -LiteralPath (Join-Path $ProjectRoot "aplicacoes\programacao\src") -Recurse -Filter "*.java")
& javac --release 17 -encoding UTF-8 -d $ProgramacaoOutput $FrameworkSources.FullName $ProgramacaoSources.FullName
if ($LASTEXITCODE -ne 0) {
    throw "Falha ao compilar o quiz de Programacao."
}

$MatematicaSources = @(Get-ChildItem -LiteralPath (Join-Path $ProjectRoot "aplicacoes\matematica\src") -Recurse -Filter "*.java")
& javac --release 17 -encoding UTF-8 -d $MatematicaOutput $FrameworkSources.FullName $MatematicaSources.FullName
if ($LASTEXITCODE -ne 0) {
    throw "Falha ao compilar o quiz de Matematica."
}

# Os fontes do framework participam da verificacao de tipos dos clientes, mas
# suas classes ficam somente no JAR reutilizavel durante a execucao.
foreach ($ApplicationOutput in @($ProgramacaoOutput, $MatematicaOutput)) {
    $GeneratedFrameworkDirectory = [System.IO.Path]::GetFullPath(
        (Join-Path $ApplicationOutput "quiz\framework"))
    $ExpectedGeneratedDirectory = [System.IO.Path]::GetFullPath(
        (Join-Path $ApplicationOutput "quiz\framework"))

    if ($GeneratedFrameworkDirectory -ne $ExpectedGeneratedDirectory) {
        throw "Diretorio de classes inesperado: $GeneratedFrameworkDirectory"
    }
    if (Test-Path -LiteralPath $GeneratedFrameworkDirectory) {
        Remove-Item -LiteralPath $GeneratedFrameworkDirectory -Recurse -Force
    }
}

& jar --create --file $FrameworkJar -C $FrameworkOutput .
if ($LASTEXITCODE -ne 0) {
    throw "Falha ao gerar o JAR do framework."
}

$TestSources = @(Get-ChildItem -LiteralPath (Join-Path $ProjectRoot "testes\src") -Recurse -Filter "*.java")
& javac --release 17 -encoding UTF-8 -d $TestesOutput `
    $FrameworkSources.FullName $MatematicaSources.FullName $TestSources.FullName
if ($LASTEXITCODE -ne 0) {
    throw "Falha ao compilar os testes."
}

Write-Host "Compilacao concluida."
Write-Host "Framework reutilizavel: $FrameworkJar"
