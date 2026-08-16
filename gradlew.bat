@ECHO OFF
REM Chama gradle (ou wrapper se existir)
IF EXIST gradlew (
  CALL gradlew %*
) ELSE (
  gradle %*
)
