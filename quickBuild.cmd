cd ./src
javac @../sources.txt -d ../build
cd ../build
jar -cvef index ./shitpad.jar @../outputs.txt
