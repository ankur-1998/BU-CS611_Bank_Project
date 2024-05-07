# Windows, get current directory path

# Add command to compile all .java files
compile:
	cls
	make clean
	javac bank_app/Main.java
	make run
	make clean

# Add Windows command to remove all .class files also inside subdirectories
clean:
	del /s /q bank_app\*.class
	del /s /q bank_app\View\*.class


run:
	java bank_app/Main



