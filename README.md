# stv-poc-shivam

A Java program that prints the Blitzy wordmark and greets Blitzy on standard output, plus a one-page static site that shows the same wordmark and greeting.

Built and tested with JDK 21.

## Run

```bash
javac -d out src/main/java/com/example/HelloWorld.java
java -cp out com.example.HelloWorld
```

## Expected output

Six lines on standard output, exit status 0, nothing on standard error:

<!-- BLITZY-LOGO-START -->
```text
####  #      ###  ##### ####  #   #
#   # #       #     #      #   # #
####  #       #     #     #     #
#   # #       #     #    #      #
####  #####  ###    #   ####    #
Hello, Blitzy!
```
<!-- BLITZY-LOGO-END -->

## Web page

`index.html` shows the same wordmark and greeting as a two-file static page (`index.html` and `styles.css`). Open it straight from disk — no build step, no server:

```bash
xdg-open index.html   # Linux
open index.html       # macOS
```
