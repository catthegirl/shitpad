cd ./src
javac @../sources.txt -d ../build
cd ../build
jar -cvef org.cat.shitpad.index ./shitpad.jar @../outputs.txt
