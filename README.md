# SemPilha OS

![SemPilha OS na TV, com o controle e a fileira de favoritos](docs/banner.png)

**[Baixar o APK de teste](https://github.com/viniciusfonsecapr-star/SemPilha-OS/releases/download/v0.9/tv.apk)** · [Experimentar no navegador](https://viniciusfonsecapr-star.github.io/SemPilha-OS/Previa.html) · [Conhecer o projeto](https://viniciusfonsecapr-star.github.io/SemPilha-OS/) · [Relatar um problema](https://github.com/viniciusfonsecapr-star/SemPilha-OS/issues)

**SemPilha OS** é o sistema (launcher) leve em português do ecossistema SemPilha, um launcher em português para quem quer ligar a TV e encontrar seus aplicativos sem percorrer fileiras de recomendações. Você já sabe usar o básico se conhece as setas, o OK e o botão Voltar.

O launcher usa os aplicativos instalados na TV. O Android, a Play Store e a tela de fábrica continuam disponíveis. Não há anúncios, vídeos de fundo nem permissão de internet no launcher. Os apps externos têm requisitos próprios.

## Escolha uma forma de navegar

As imagens abaixo vêm da prévia interativa com dados de demonstração. Os ícones e as entradas reais dependem da TV.

| Simples · o modo inicial | Avançado · mais atalhos |
| --- | --- |
| ![Tela simples](docs/inicio.jpg) | ![Barra de favoritos do modo avançado](docs/avancado.jpg) |
| Abra **Editar** para escolher até cinco favoritos. A dica no rodapé acompanha o foco. | Segure **OK** para mover, trocar ou remover um favorito. O app continua instalado. |
| **Letras maiores** | **Acesso rápido** |
| ![Grade com cinco colunas](docs/grande.jpg) | ![Painel com rede, som e entradas](docs/painel.jpg) |
| O botão **Aa** aumenta os títulos, nomes e dicas. A grade passa de seis para cinco colunas. | No Avançado, pressione **↑** nos favoritos para abrir o painel. **↓** leva à grade e à Play Store. |

O modo, o tamanho do texto e a ordem dos favoritos ficam salvos no aparelho. O cartão **Último app** usa apenas o identificador do aplicativo mais recente aberto pela grade ou pelos favoritos. Se ele já for favorito, recebe uma indicação no próprio cartão.

## Instale na TV

**Versão 0.9 para testes** · Android TV ou Google TV com Android 6 ou superior. Não funciona em Roku TV, webOS ou Tizen. A marca da TV, por si só, não determina o sistema.

<table>
  <tr>
    <td align="center" width="210">
      <img src="docs/qr-download-v09.png" alt="QR Code para baixar SemPilha OS v0.9" width="170" /><br />
      <sub>Escaneie para baixar o <code>tv.apk</code></sub>
    </td>
    <td>
      <strong>Download direto:</strong> <a href="https://github.com/viniciusfonsecapr-star/SemPilha-OS/releases/download/v0.9/tv.apk">tv.apk (v0.9)</a><br />
      Aponte a câmera do celular para baixar o APK e depois transfira para a TV via pendrive ou aplicativo de envio.
    </td>
  </tr>
</table>

1. Baixe [tv.apk na publicação oficial do projeto](https://github.com/viniciusfonsecapr-star/SemPilha-OS/releases/tag/v0.9). Pelo celular, salve o arquivo e transfira para a TV. Você também pode usar um pendrive compatível com o aparelho.
2. Abra o arquivo **na TV**. Se o Android pedir, autorize apenas o aplicativo usado para abrir o APK e revogue a permissão depois da instalação.
3. Escolha **Abrir**. Teste primeiro como aplicativo, com a tela de fábrica habilitada. Se preferir, pule as boas-vindas. O botão **Boas-vindas** permite voltar a elas.
4. Use **OK** para abrir, **Voltar** para retornar e **Home** para testar a tela inicial. Alguns fabricantes reservam Home para o launcher original. Não desative componentes do sistema.
5. Para remover, restaure a tela original se necessário e escolha **Configurações → Aplicações → SemPilha OS → Desinstalar**. Isso apaga as preferências locais.

<details>
<summary>Como verificar o arquivo baixado</summary>

O APK de desenvolvimento tem 54.201 bytes. SHA-256 da versão 0.9 publicada:

```text
ECCA6F8393599DEE5E071F8916F009F8BC8D935F885897C69FBE9164E7F86D35
```

No PowerShell, execute `Get-FileHash .\tv.apk -Algorithm SHA256` na pasta do download. Compare o resultado antes de instalar.

</details>

## O que depende do aparelho

| Primeira abertura | Entradas HDMI |
| --- | --- |
| ![Boas-vindas opcionais](docs/boas-vindas.jpg) | ![Exemplo de entradas da TV](docs/entradas.jpg) |
| Netflix, Prime Video, YouTube e Downloader abrem quando reconhecidos. **Ver na loja** consulta a ficha oficial. Nenhum deles vem embutido. | A TV decide se expõe as portas e permite trocar a fonte. Se o pedido não funcionar, use **Source** ou **Input** no controle. |

A grade lista uma atividade de TV por pacote compatível com `LEANBACK_LAUNCHER`. Apps exclusivos de celular podem não aparecer. As pesquisas de Play to Peer e Haze Pro são sugestões por nome, sem identificação confirmada. Confira o desenvolvedor antes de instalar.

**Validação até aqui.** A instalação, a abertura e o acesso aos aplicativos foram observados em uma TV com Android 9. Nela, Home voltou à tela de fábrica. A troca HDMI, o toque longo em diferentes controles e o desempenho em outras marcas ainda precisam de testes. Não há garantia de ganho de velocidade.

## Para desenvolver

| Caminho | Conteúdo |
| --- | --- |
| [src/Home.java](src/Home.java) e [AndroidManifest.xml](AndroidManifest.xml) | Launcher nativo, navegação, preferências e integrações do Android |
| [res](res) | Ícone, banner de TV, símbolos e animações de foco |
| [Previa.html](Previa.html) | Demonstração interativa local com setas, Enter e Esc |
| [index.html](index.html) e [site.css](site.css) | Página pública responsiva |
| [docs](docs) | [Símbolo SVG](docs/simbolo.svg), [marca PNG](docs/marca.png), [banner](docs/banner.png) e capturas |
| [build.ps1](build.ps1) | Compilação e assinatura de desenvolvimento em Windows |
| [teste.cjs](teste.cjs) e [site-test.cjs](site-test.cjs) | Testes da prévia e da página, com geração do banner |

### Prévia e testes

Baixe o [projeto completo em ZIP](https://github.com/viniciusfonsecapr-star/SemPilha-OS/archive/refs/heads/main.zip), extraia e abra `index.html`. A prévia usa armazenamento local e simula a abertura de aplicativos. Para executar os testes, use Node.js, npm e Microsoft Edge instalados.

```sh
npm ci
npm test
```

Os testes cobrem favoritos, reabertura, modos de navegação, HDMI simulado, toque longo, texto grande e galeria em cinco larguras. As capturas são geradas em `build/`. O teste da página também gera `docs/banner.png`.

### Compilar o APK

Ambiente testado com PowerShell 7, JDK 25 no PATH, Android SDK Platform 34 e Build Tools 34.0.0 no Windows. Com o SDK configurado:

```powershell
./build.ps1 -Sdk $env:ANDROID_HOME
```

Também é possível indicar só a pasta das ferramentas com `-Tools`. Nesse caso, sem a plataforma local, o script usa curl e tar para baixar e verificar o arquivo do Google. O resultado é `SemPilhaOS-debug.apk`. A compilação não instala nada na TV.

Mantenha a chave e a senha geradas em `build/` fora do Git. Uma compilação com outro certificado não atualiza a instalação original. O identificador interno do aplicativo foi preservado para manter a compatibilidade.


## Ecossistema SemPilha

- **[Site oficial (SemPilha OS + Controle de TV)](https://sempilha-site-preview.vercel.app)**
- **[SemPilha Controle de TV (App Android)](https://github.com/viniciusfonsecapr-star/SemPilha-Controle)** — controle remoto Wi-Fi, IR e Bluetooth para celular

## Colabore com um teste

Ao [abrir uma issue](https://github.com/viniciusfonsecapr-star/SemPilha-OS/issues/new), informe modelo, versão do Android, tipo de controle, passos e resultado esperado. Oculte contas, endereços de rede, números de série e códigos de pareamento.

O código está disponível para consulta pública. O autor ainda não definiu uma licença de redistribuição.
