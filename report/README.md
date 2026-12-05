# LaTeX report

This directory contains a starter report for the Music Genre Trees project.
Edit `main.tex` and replace the prompts with your report content.

## Install a LaTeX distribution

Install [MiKTeX](https://miktex.org/download) or [TeX Live](https://www.tug.org/texlive/).
Make sure the distribution's binary directory is on `PATH`, then open a new
terminal.

Check that the compiler is available:

```powershell
pdflatex --version
```

## Build on Windows

From the repository's `report` directory, run:

```powershell
pdflatex main.tex
```

This creates `main.pdf`. Generated build files and PDFs are ignored by Git.
