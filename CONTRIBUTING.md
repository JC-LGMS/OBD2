# Contribuer à OBD2

Les propositions de modification sont bienvenues : correction de bogue,
comportement qui ne correspond pas à `AGENTS.md`, traduction, accessibilité.

## Avant d'ouvrir une demande

1. Lire `AGENTS.md` : il décrit les règles du projet (architecture, outillage,
   pièges déjà rencontrés). Une modification qui les contredit sera refusée même
   si elle fonctionne.
2. Compiler et lancer les tests unitaires :

   ```powershell
   .\gradlew.bat :app:testDebugUnitTest --console=plain --offline
   ```

   Les tests instrumentés (`:app:connectedDebugAndroidTest`) ont besoin d'un
   émulateur ou d'un appareil et modifient les données de l'application : les
   lancer sur un appareil dédié, jamais sur celui du quotidien. La release se
   construit par `:app:assembleRelease` (elle exige `keystore.properties`, non
   versionné).
3. Une seule modification par demande. Un correctif et une fonctionnalité dans
   le même commit ne peuvent pas être relus ni annulés séparément.

## Signer ses commits (DCO)

Chaque commit doit porter la ligne `Signed-off-by` :

```powershell
git commit -s -m "Correctif : ..."
```

Elle atteste le texte ci-dessous (Developer's Certificate of Origin 1.1) :

> **Developer's Certificate of Origin 1.1**
>
> By making a contribution to this project, I certify that:
>
> (a) The contribution was created in whole or in part by me and I have the
> right to submit it under the open source license indicated in the file; or
>
> (b) The contribution is based upon previous work that, to the best of my
> knowledge, is covered under an appropriate open source license and I have the
> right under that license to submit that work with modifications, whether
> created in whole or in part by me, under the same open source license (unless
> I am permitted to submit under a different license), as indicated in the file;
> or
>
> (c) The contribution was provided directly to me by some other person who
> certified (a), (b) or (c) and I have not modified it.
>
> (d) I understand and agree that this project and the contribution are public
> and that a record of the contribution (including all personal information I
> submit with it, including my sign-off) is maintained indefinitely and may be
> redistributed consistent with this project or the open source license(s)
> involved.

## Double licence : ce que la signature ajoute

OBD2 est distribué sous **AGPL-3.0-only** *et* sous **licence commerciale**
sur demande (voir `LICENSING.md`). En signant, vous acceptez en outre que votre
contribution soit distribuée par l'auteur **sous l'une ou l'autre de ces deux
licences**. Sans cet accord, le code reçu ne pourrait pas être inclus dans une
version vendue — et la double licence deviendrait impossible pour la partie
concernée.

Vous restez l'auteur de votre contribution : elle est publiée sous votre nom
dans l'historique Git, et votre mention de copyright est conservée.

## Ce qui ne sera pas accepté

- Un code copié d'un projet sous licence incompatible (GPL, AGPL d'un autre
  auteur, CC BY-SA, code propriétaire) : il ne peut pas être relicencié.
- Une nouvelle dépendance sans nécessité : les bibliothèques actuelles couvrent
  déjà le besoin, et chacune ajoute une licence à honorer.
- Une modification de `appVersionName`/`versionCode` à la main sans livraison :
  le numéro n'avance qu'avec une évolution livrée (voir `AGENTS.md`).
