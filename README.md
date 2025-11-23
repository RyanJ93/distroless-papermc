# Distroless PaperMC 

A Docker image for the PaperMC Minecraft server built as a distroless image for improved security and reduced size. This image includes a [PaperMC downloader](https://github.com/RyanJ93/papermc-downloader) to automatically fetch the desired version of PaperMC based on given environenment variables. <br />
This image supports both x86_64 (amd64) and aarch64 (arm64) architectures, and it is based on the [distroless-zulu-jre](https://hub.docker.com/r/enricosola/distroless-zulu-jre) image, a distroless image with the Azul Zulu JRE for Java 25 inside.

## Usage

To run your personal PaperMC server using this image, you simply need to run this image like this:

```bash
docker run enricosola/distroless-papermc:latest
```

By default latest PaperMC version will be downloaded. You can specify a different version by setting the `MC_VERSION` environment variable as well as the `MC_BUILD` variable to specify a specific build of that version, for example:

```bash
docker run enricosola/distroless-papermc:latest -e MC_VERSION=1.20.4 -e MC_BUILD=315
```

You can also pass additional Java arguments using the `MC_OPTS` environment variable, for example:

```bash
docker run enricosola/distroless-papermc:latest -e MC_OPTS="-Xmx2G -Xms2G"
```

Furthermore, you can automatically accept the Minecraft EULA by setting the `EULA` environment variable to `TRUE`:

```bash
docker run enricosola/distroless-papermc:latest -e EULA=TRUE
```

To persist your server data you can mount a volume to the `/data` directory:

```bash
docker run -v /path/to/your/minecraft/data:/data enricosola/distroless-papermc:latest
```

## Building the Image

To build the image, run the following command from the root of the repository:

```bash
docker buildx build .
```

Supported platforms: `linux/amd64`, `linux/arm64`.

## License

This work is licensed under a
[Creative Commons Attribution-NonCommercial-ShareAlike 4.0 International License][cc-by-nc-sa].

[![CC BY-NC-SA 4.0][cc-by-nc-sa-image]][cc-by-nc-sa]

[cc-by-nc-sa]: http://creativecommons.org/licenses/by-nc-sa/4.0/
[cc-by-nc-sa-image]: https://licensebuttons.net/l/by-nc-sa/4.0/88x31.png
[cc-by-nc-sa-shield]: https://img.shields.io/badge/License-CC%20BY--NC--SA%204.0-lightgrey.svg

*Azul® and Zulu® are trademarks of Azul Systems, Inc. This project is not affiliated with, endorsed by, or sponsored by Azul Systems.*<br />
*This project is not affiliated with, endorsed by, or sponsored by PaperMC.*

Developed with ❤️ by [Enrico Sola](https://www.enricosola.dev).
