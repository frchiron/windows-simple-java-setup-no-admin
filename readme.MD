# Windows Simple Java Setup no admin

This describes how to setup a **very simple** Java development environment on a Windows machine when one has no administration rights

It mainly relies on portable software versions.

> This setup is really for simple Java projects, it may not handle all production Java projects (for example if the project uses TestContainers)

## Setup installation

### Jdk
* Download Windows JDK portable version (`zip` extension) from https://jdk.java.net/25/ 
* Unzip it on your machine, for example in `C:\Users\<myUser>\Apps\jdk\jdk-25`

## Maven
* Download Maven portable version (`zip extension`) from https://maven.apache.org/download.cgi
* Unzip it on your machine, for example in `C:\Users\<myUser>\Apps\maven-3.9.11\apache-maven-3.9.11`

### Git
* Download Git Portable version from https://git-scm.com/downloads/win (section `Portable ("thumbdrive edition")`)
* Unzip it on your machine, for example in `C:\Users\<myUser>\Apps\Git`
* Once extracted, you can run `git-bash.exe` 

### Intellij
* Download Intellij Community Edition portable version (`.zip` extension ) from https://www.jetbrains.com/idea/download/?section=windows
* Unzip it on your machine, for example in `C:\Users\<myUser>\Apps\ideaIC-2025.2.1.win`
* Run Intellij and update its settings for `Git`, `Maven` and `jdk`

### Environment variables
* Open `Git Bash` and create a `.bash_profile` in your `$HOME` folder

```
cd $HOME
echo "export JAVA_HOME=\$HOME/Apps/jdk/jdk-25" > .bash_profile
echo "export PATH=\$PATH:\$HOME/Apps/maven-3.9.11/apache-maven-3.9.11/bin:\$HOME/Apps/jdk/jdk-25/bin" >> .bash_profile

# Note : paths needs to be updated accordingly to where you extracted jdk & maven
```
* Open a new `Git Bash` windows and make sure command lines `git`, `mvn` and `javac` are available

```
$ which git
/mingw64/bin/git

$ mvn -v
Apache Maven 3.9.11 (3e54c93a704957b63ee3494413a2b544fd3d825b)
Maven home: C:\Users\<myUser>\Apps\maven-3.9.11\apache-maven-3.9.11
Java version: 25, vendor: Oracle Corporation, runtime: C:\Users\<myUser>\Apps\jdk\jdk-25
Default locale: en_US, platform encoding: UTF-8
OS name: "windows 11", version: "10.0", arch: "amd64", family: "windows"

$ javac -version
javac 25
```

## Check everything is ok

* with `Git Bash`, go to your java project folder and makes sure the maven build is ok

```
cd $HOME/Projects/windows-simple-java-setup-no-admin
mvn clean install

# [INFO] ------------------------------------------------------------------------
# [INFO] BUILD SUCCESS
```


## Additionals

### Npm
* Download standalone NodeJS zip file from https://nodejs.org/en/download
* Unzip it your on your machine, for example in `C:\Users\<myUser>\Apps\node`
* Once extracted, open a Git Bash session, go your `$HOME` directory and add nodejs folder in `PATH`
```
cd $HOME
echo "export PATH=\$PATH:\$HOME/Apps/node" >> .bash_profile
```

## Miscellaneous
