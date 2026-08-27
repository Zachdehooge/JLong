package dev.zachdehooge.JLong;

public class JLong {
    static void main(String[] args) {
        if (args.length < 2) {
            IO.println("Usage: jl <server> <logfile>");
        }
        if (args.length >= 2){
            String server = args[0];
            String file = args[1];
            IO.println("Server: " + server);
            IO.println("File: " + file);
        }
    }
}
