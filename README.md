   1. Modelo Tradicional (Multi-Activity no Android)  
No modelo antigo do Android, cada tela funcionava como se fosse um espaço separado dentro do app. Para ir de uma tela para outra, era como sair de um ambiente e entrar em outro completamente diferente.  
O problema é que cada uma dessas telas (Activities) precisava de toda uma configuração própria, o que deixava o desenvolvimento mais trabalhoso e cheio de detalhes repetitivos.  
Além disso, esse modelo dificultava muito o reaproveitamento de código. Se você quisesse criar o mesmo app para iOS, praticamente nada do que foi feito no Android poderia ser usado — era necessário desenvolver tudo novamente do zero, seguindo outra lógica.

   3. Modelo Moderno (Single Activity no contexto Multiplataforma)  
Já no modelo mais moderno, usando Single Activity, o app funciona como se fosse um único espaço onde o conteúdo vai mudando dinamicamente. Em vez de várias telas separadas, você tem uma única Activity, e o que muda são os componentes exibidos nela — como se fossem diferentes "cenários" sendo trocados rapidamente na mesma estrutura.  
A principal diferença é que o app não precisa ficar abrindo e fechando telas o tempo todo. Ele simplesmente atualiza o que está sendo exibido, o que torna tudo mais leve e organizado.

   5. Impacto no reaproveitamento de código  
Essa mudança faz uma grande diferença no desenvolvimento multiplataforma. Como a lógica da aplicação fica mais centralizada e desacoplada da estrutura de telas do sistema operacional, fica muito mais fácil compartilhar código entre Android e iOS.  
Ou seja, com o modelo moderno, você consegue reaproveitar boa parte da lógica do app, economizando tempo e esforço — algo que era bem mais difícil no modelo antigo baseado em várias Activities.


### Build and Run Android Application

To build and run the development version of the Android app, use the run configuration from the run widget
in your IDE’s toolbar or build it directly from the terminal:
- on macOS/Linux
  ```shell
  ./gradlew :composeApp:assembleDebug
  ```
- on Windows
  ```shell
  .\gradlew.bat :composeApp:assembleDebug
  ```

### Build and Run iOS Application

To build and run the development version of the iOS app, use the run configuration from the run widget
in your IDE’s toolbar or open the [/iosApp](./iosApp) directory in Xcode and run it from there.

---

Learn more about [Kotlin Multiplatform](https://www.jetbrains.com/help/kotlin-multiplatform-dev/get-started.html)…
