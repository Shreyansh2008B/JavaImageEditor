# Java Image Editor

A lightweight command-line image processing tool built in Java using `java.awt.image.BufferedImage` and `javax.imageio.ImageIO`.

## Features

* **Grayscale Conversion:** Converts color images into grayscale using pixel manipulation.
* **Image Rotation:** Rotates images (90° clockwise, 180°, etc.) by remapping pixel coordinates.
* **Blur Filter:** Applies a smoothing/blur effect across image pixels.
* **Custom File Input & Output:** Prompts for input file paths with validation (`java.nio.file`) and automatically saves processed images with numbered output filenames.

## Project Structure

```text
JavaImageEditor/
├── Images/          # Sample input and processed output images
├── ImageEditor.java # Core pixel-manipulation and filter logic
├── Main.java        # Entry point and CLI user input handling
└── .gitignore       # Ignores compiled .class files
```

## Getting Started

### Prerequisites
* **Java Development Kit (JDK)** 8 or higher

### Compile and Run

1. **Clone the repository:**
   ```bash
   git clone https://github.com
   cd JavaImageEditor
   ```

2. **Compile the Java source files:**
   ```bash
   javac Main.java ImageEditor.java
   ```

3. **Run the application:**
   ```bash
   java Main
   ```

## License

This project is open-source and available under the [MIT License](LICENSE).
