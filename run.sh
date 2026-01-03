#!/bin/bash

# Script para compilar e executar o projeto iPhone

echo "🔨 Compilando o projeto..."
javac -d bin -sourcepath src src/com/iphone/dispositivo/Main.java

if [ $? -eq 0 ]; then
    echo "✅ Compilação concluída com sucesso!"
    echo ""
    echo "🚀 Executando o projeto..."
    echo ""
    java -cp bin com.iphone.dispositivo.Main
else
    echo "❌ Erro na compilação!"
    exit 1
fi
