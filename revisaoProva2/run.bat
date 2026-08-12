@echo off
cd /d "c:\Users\Betania Almeida\PROJETOS JAVA\revisaoProva2"
javac -d bin src\revisaoprova2\No.java src\revisaoprova2\LSEncadeada.java src\revisaoprova2\TesteLSE.java
java -cp bin revisaoprova2.TesteLSE
pause
