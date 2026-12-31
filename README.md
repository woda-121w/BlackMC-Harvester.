# BlackMC Harvester — baza projektu

Projekt startowy moda Fabric dla Minecraft Java 1.21.11.

## Co działa w tej wersji
- Rejestruje klawisz `H`.
- `H` włącza/wyłącza tryb pomocniczy i pokazuje komunikat na ekranie.

## Czego jeszcze NIE robi
Ta wersja nie chodzi po farmie, nie niszczy bloków, nie podnosi przedmiotów i nie sadzi brodawek. To celowo tylko kompilowalna baza do dalszego rozwijania i testowania. Nie obchodzi antycheata ani zabezpieczeń serwera.

## Wymagania
- Java 21
- Gradle 8.14 lub nowszy zgodny z użytym Loom
- Minecraft 1.21.11
- Fabric Loader 0.18.1

## Budowanie lokalnie
Uruchom w katalogu projektu:
`gradle build`

Gotowy plik JAR powinien znaleźć się w `build/libs/`.

## Uwaga
Przed użyciem na BlackMC upewnij się, że administracja dopuszcza konkretny sposób automatyzacji. Zgoda na sam mod nie musi oznaczać zgody na każdą funkcję.
