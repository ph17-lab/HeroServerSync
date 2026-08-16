# HeroPackSync (Forge 1.7.10)

Objetivo
--------
Sincronizar/verificar HeroPacks entre servidor e cliente para evitar mensagens/reloads desnecessários do Fisk Heroes.

Requisitos
---------
- Java JDK compatível com Forge 1.7.10 (Java 7/8 tipicamente).
- Gradle (ou gere o Gradle Wrapper com `gradle wrapper`).
- Minecraft ForgeGradle e ambiente de desenvolvimento para 1.7.10 (setupDecompWorkspace, etc.).

Estrutura do projeto
--------------------
- src/main/java/... (código fonte)
- src/main/resources/mcmod.info
- build.gradle

Como compilar (local)
---------------------
1. Se você não tem o Gradle Wrapper, execute:
   gradle wrapper

2. Se estiver usando ForgeGradle (1.2-SNAPSHOT na configuração), para preparar o workspace:
   ./gradlew setupDecompWorkspace

   Nota: esse comando baixa dependências do Forge; requer internet.

3. Build final:
   ./gradlew build

4. O JAR gerado ficará em build/libs/HeroPackSync-1.7.10-1.0.0.jar (ou similar). Renomeie para HeroPackSync-1.7.10.jar se quiser.

Instalação
----------
- Colocar o JAR gerado na pasta mods do servidor e na pasta mods do cliente.

Observações finais
------------------
- O mod é conservador: não altera arquivos do jogador e não baixa nem substitui HeroPacks.
- Para integração total com Fisk Heroes, se o Fisk possuir API pública, podemos adaptar o mod para usar a API diretamente (preferível). Caso queira, me passe a versão exata do Fisk Heroes e/ou os pacotes/classes que expõe; eu ajusto a integração por reflection/API.
