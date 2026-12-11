## 1. Objectius

- Executar i interpretar les proves unitàries existents.
- Dissenyar casos de prova **normals, límit i invàlids**.
- Aplicar el patró **AAA** (Arrange, Act, Assert).
- Detectar un defecte, corregir-lo i executar proves de regressió.
- Documentar els resultats amb evidències.

## 2. Preparació (10 minuts)

Obre FitnessAppB amb Android Studio. Crea una branca de treball `practica-tests-unitaris`.

Localitza els fitxers següents dins de `app/src/`:

```
main/java/org/insbaixcamp/fitnessappb/utils/CalculadoraIMC.kt
test/java/org/insbaixcamp/fitnessappb/CalculadoraIMCUnitTest.kt
```

Comprova que `app/build.gradle.kts` conté `testImplementation(libs.junit)`. El projecte ja incorpora aquesta dependència. No cal afegir-ne cap ni iniciar un emulador.

La funció que provarem és:

```kotlin
fun calcularIMC(pes: Double, alçada: Int): Double {
    if (alçada <= 0 || pes < 0) return 0.0
    val alturaMetros = alçada.toDouble() / 100
    val imc = pes / (alturaMetros * alturaMetros)
    return round(imc * 100) / 100
}
```

## 3. Activitat 1. Analitza les proves existents (15 minuts)

Obre `CalculadoraIMCUnitTest.kt`. Prem el botó verd d’execució al costat del nom de la classe i executa totes les proves de la classe.

També pots executar totes les proves locals del mòdul des del terminal de Windows:

```powershell
.\gradlew.bat :app:testDebugUnitTest
```

En Linux o macOS: `./gradlew :app:testDebugUnitTest`.

El fitxer conté set mètodes anotats amb `@Test`. Alguns comproven més d’un cas.

Completa aquesta taula amb les dades del codi i els resultats reals:

| Mètode existent | Entrades | Resultat esperat | Tipus de cas | Passa/falla |
| --- | --- | --- | --- | --- |
| `testCalcularIMC_ValorsStandard` | `pes = 75.0`, `alçada = 175` | 24.49 | Cas vàlid | Passa |
| `testCalcularIMC_AlçadaBaixa` | `pes = 65.0`, `alçada = 110` | 53.72 | Cas vàlid | Passa |
| `testCalcularIMC_AlçadaAlta` | `pes = 80.0`, `alçada = 230` | 15.12 | Cas vàlid | Passa |
| `testCalcularIMC_PesVariat` | `(60.0, 170)` i `(92.0, 185)` | `20.76` i `26.88` | Cas vàlid | Passa |
| `testCalcularIMC_PesZero` | `pes = 0.0`, `alçada = 180` | 0.0 | Cas invàlid | Passa |
| `testCalcularIMC_AlçadaZeroOInvalida` | `(75.0, 0)` i `(75.0, -160)` | `0.0` i `0.0` | Cas invàlid | Passa |
| `testCalcularIMC_PesNegatiu` | `pes = -65.0`, `alçada = 175` | 0.0 | Cas invàlid | Passa |

Respon: per què hi ha set mètodes però més de set combinacions d’entrada?

- Perquè alguns mètodes fan més d'una comprovació alhora , provant dues parelles de dades diferents dins del mateix test

 Quina funció té el tercer paràmetre d’`assertEquals`? 

- És el marge de tolerància  que indica la diferència màxima permesa en comparar números decimals.

Per què no cal un emulador?

- Perquè són proves unitàries locals que només avaluen lògica de Kotlin i s'executen directament a la JVM de l'ordinador, sense necessitar interfície ni sistema Android.

Adjunta una captura del resultat inicial. Si una prova falla, registra el missatge abans de modificar el codi.

<img width="1716" height="917" alt="image" src="https://github.com/user-attachments/assets/19c40c47-4e3a-4b43-b09a-fffab2fe5551" />

## 4. Activitat 2. Amplia les proves (25 minuts)

1. Exemple guiat: patró AAA

Afegeix aquest mètode dins de la classe existent:

```kotlin
@Test
fun calcularIMC_pes80Alcada200_retorna20() {
    // Arrange: prepara les dades
    val pes = 80.0
    val alcada = 200

    // Act: executa la funció
    val resultat = CalculadoraIMC.calcularIMC(pes, alcada)

    // Assert: comprova el resultat
    assertEquals(20.0, resultat, 0.000001)
}
```

Utilitza els imports de JUnit 4 que ja hi ha al fitxer. El marge petit permet comparar valors `Double` sense acceptar una diferència d’una centèsima.

### Exercici autònom

Calcula els resultats esperats de manera independent, amb una calculadora i la fórmula `IMC = pes / (alçada en metres)²`. Arrodoneix a dos decimals. No utilitzis la funció que estàs provant per obtenir el resultat esperat.

Escriu un mètode `@Test` per a cadascun dels cinc casos següents:

| ID | Pes (kg) | Alçada (cm) | Objectiu | Resultat esperat |
| --- | --- | --- | --- | --- |
| U01 | 72.5 | 175 | Pes decimal | 23.67 |
| U02 | 65.0 | 173 | Arrodoniment | 21.72 |
| U03 | 1.0 | 1 | Límit positiu matemàtic | 10000.0 |
| U04 | 0.0 | 0 | Dues entrades nul·les en valor | 0.0 |
| U05 | -0.01 | 180 | Pes negatiu pròxim a zero | 0.0 |

El cas U03 és un cas tècnic, no un valor clínic realista. La funció actual no defineix límits fisiològics.

Requisits: noms descriptius, patró AAA, una comprovació principal per mètode i tolerància de `0.000001` per als resultats decimals. Executa les proves noves i les existents. Ara hi ha d’haver 13 mètodes a la classe (7 originals, 1 guiat i 5 autònoms).

## 5. Activitat 3. Detecta una regressió (15 minuts)

En aquesta activitat introduiràs un error de manera controlada.

1. Desa el codi correcte en un commit o conserva una còpia del fitxer.
2. A `CalculadoraIMC.kt`, canvia temporalment `return round(imc * 100) / 100` per `return round(imc)`.
3. Executa totes les proves de la classe.
4. Anota dos mètodes que fallen, el resultat esperat i el resultat real.
5. Restaura la línia original i executa totes les proves de nou.

| Mètode | Esperat | Obtingut amb el defecte | Resultat després de restaurar |
| --- | --- | --- | --- |
| testCalcularIMC_ValorsStandard | 24.49 | 24.0 | 24.49 |
| testCalcularIMC_U01_PesDecimal | 23.67 | 24.0 | 23.67 |

Explica per què algunes proves poden continuar passant malgrat el defecte. Adjunta una captura amb proves fallides i una altra després de restaurar el codi.

- Proves de valors invàlids: Quan el pes o l'alçada són zero o negatius, la funció retorna 0.0 directament abans d'arribar a la línia modificada, i round continua sent 0.0.
- Càlculs que ja donaven un resultat exacte: Si el resultat d'un IMC ja és un número enter , arrodonir amb decimals o sense decimals dona exactament el mateix número, així que la prova passa igualment.

<img width="1685" height="765" alt="image 1" src="https://github.com/user-attachments/assets/748671ae-12cf-4f46-b053-2c2f9ad25d33" />

<img width="1680" height="878" alt="3" src="https://github.com/user-attachments/assets/1c732e28-c70a-422d-aada-48c4ab0203db" />


## 6. Activitat 4. Nou requisit: valors no finits (15 minuts)

El tipus `Double` permet representar `Double.NaN` i `Double.POSITIVE_INFINITY`. La funció original no rebutja explícitament aquests valors.

**Nou requisit de la pràctica:** si el pes no és finit, la funció ha de retornar `0.0`. Aquest requisit és una ampliació del comportament original, no un requisit documentat al repositori.

Aplica el cicle Red–Green–Refactor:

1. **Red:** crea dues proves independents amb alçada 170 cm, una per a `Double.NaN` i una per a `Double.POSITIVE_INFINITY`. El resultat esperat és `0.0`. Executa-les abans de canviar la funció.
2. **Green:** modifica la validació inicial perquè rebutgi també els pesos no finits. Pista: consulta `pes.isFinite()`.
3. **Refactor:** revisa la llegibilitat del codi i evita canvis innecessaris. Executa totes les proves.

Documenta el resultat abans i després del canvi. 

Explica per què comprovar només `pes < 0` no és suficient.

- Perquè ni l'infinit positiu ni NaN són números negatius: l'infinit és un número positiu gegant i NaN no és ni positiu ni negatiu. Com que cap dels dos és més petit que zero, es colen pel filtre original com si fossin pesos normals.

<img width="1642" height="847" alt="4" src="https://github.com/user-attachments/assets/51b87d1a-edaa-4614-888a-96b9e95ec52d" />

Resultat abans del canvi: Fallen les 2 proves noves perquè retornen NaN i Infinity en lloc de 0.0.

<img width="1657" height="890" alt="5" src="https://github.com/user-attachments/assets/1e48e81e-03a4-41f7-a291-3de59577439e" />

Resultat després del canvi: En afegir !pes.isFinite(), passen les 2 proves en verd.

<img width="1465" height="759" alt="6" src="https://github.com/user-attachments/assets/114e3119-8e04-47f8-892b-56b9fe89c504" />

Aqui surten les 15 proves correctament executades.


### Resum d'execució
* **Proves executades:** 15
* **Proves correctes:** 15
* **Proves fallides:** 0

### Limitació de les proves realitzades
Aquestes proves són purament unitàries i s'executen sobre la JVM; per tant, només validen la lògica interna de càlcul del mètode `calcularIMC` de manera aïllada. No comproven la interfície gràfica (UI), ni si els camps de text de la pantalla accepten lletres o símbols en lloc de números, ni la navegació o el comportament real de l'aplicació en un dispositiu Android.

## 7. Lliurament (10 minuts)

Lliura l’enllaç al repositori i a la branca de treball, els fitxers Kotlin modificats i un informe `informe-proves-unitaries.md` amb:

- Taules de les activitats 1, 2 i 3 completades.
- Respostes a les preguntes i evidències del cicle Red–Green.
- Captures de l’execució inicial, de la regressió i de l’execució final.
- Nombre de proves executades, correctes i fallides.
- Una limitació de les proves realitzades.

El resultat final esperat és de 15 mètodes de prova correctes a `CalculadoraIMCUnitTest`, si no has eliminat ni afegit altres mètodes. L’execució de tot el mòdul pot incloure altres proves, com `ExampleUnitTest`.

No lliuris el defecte temporal de l’activitat 3. Conserva la millora de l’activitat 4.

## 8. Criteris d’avaluació

| Criteri | Punts |
| --- | --- |
| Anàlisi i interpretació de les proves existents | 2 |
| Cinc casos nous correctes i exemple guiat | 3 |
| Detecció i restauració de la regressió | 2 |
| Proves del nou requisit i correcció de la validació | 2 |
| Informe, evidències i qualitat del codi | 1 |
| **Total** | **10** |

## 9. Ampliació opcional

Executa les proves amb cobertura des d’Android Studio (`Run with Coverage`, si està disponible). Analitza la cobertura de `CalculadoraIMC`. Explica per què una cobertura elevada no garanteix que tots els resultats siguin correctes.

## 10. Checklist final

- [ ]  He mantingut les proves originals.
- [ ]  He calculat els resultats esperats independentment.
- [ ]  He comprovat casos normals, límit i invàlids.
- [ ]  He observat una prova fallida abans de corregir el defecte.
- [ ]  He executat les proves de regressió.
- [ ]  He documentat els resultats reals.

**Referència:** apunts `Teoria_testing_Android_DAM.md`, apartats de proves unitàries, patró AAA i regressió.
