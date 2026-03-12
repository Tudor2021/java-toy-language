#!/bin/bash

# define paths
JAVAFX_LIB="javafx-sdk-23.0.1/lib"
SRC_DIR="src"
OUT_DIR="bin"

# clean and create output directory
rm -rf $OUT_DIR
mkdir -p $OUT_DIR

# compile
echo "Compiling..."
find $SRC_DIR -name "*.java" > sources.txt
javac -d $OUT_DIR --module-path $JAVAFX_LIB --add-modules javafx.controls,javafx.fxml @sources.txt

# copy resources
mkdir -p $OUT_DIR/gui/resources
cp src/gui/resources/*.fxml $OUT_DIR/gui/resources/


# run
if [ $? -eq 0 ]; then
    echo "Running..."
    java --module-path $JAVAFX_LIB --add-modules javafx.controls,javafx.fxml -cp $OUT_DIR gui.MainApp
else
    echo "Compilation failed."
fi

rm sources.txt
