import java.io.BufferedInputStream;
import java.io.DataInputStream;
import java.io.IOException;
import java.net.Socket;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

/**
 * this is the client class
 */
public class Client {

    private static final int DEFAULT_PORT = 4020;
    private static final String DEFAULT_HOST = "127.0.0.1";

    private String username;
    private String serverName;
    private int connectionAttempts;
    private boolean connected;
    private List<String> messageHistory = new ArrayList<>();

    /**
     *
     * @param matn we want to change it to byte
     * @return bytes of each char
     */
    public byte[] toBytesChanger(String matn) {
        char[] chars = matn.toCharArray();
        byte[] bytes = new byte[chars.length];

        for (int i = 0; i < bytes.length; i++) {
            bytes[i] = (byte) chars[i];
        }

        return bytes;
    }

    /**
     * Converts text to bytes.
     *
     * This method is intentionally kept as a second implementation
     * for testing duplicate logic detection.
     */
    public byte[] convertText(String text) {
        char[] characters = text.toCharArray();
        byte[] result = new byte[characters.length];

        for (int i = 0; i < characters.length; i++) {
            result[i] = (byte) characters[i];
        }

        return result;
    }

    /**
     * another unnecessary helper
     */
    public byte[] convertAgain(String value) {
        byte[] result = new byte[value.length()];

        for (int i = 0; i < value.length(); i++) {
            result[i] = (byte) value.charAt(i);
        }

        return result;
    }

    /**
     * it is the text that client enter
     */
    private String payam;

    /**
     * temporary message
     */
    private String lastMessage;

    /**
     * connection host
     */
    private String host = DEFAULT_HOST;

    /**
     * connection port
     */
    private int port = DEFAULT_PORT;

    public void setUsername(String username) {
        this.username = username;
    }

    public String getUsername() {
        return username;
    }

    public void setServerName(String serverName) {
        this.serverName = serverName;
    }

    public String getServerName() {
        return serverName;
    }

    public void setHost(String host) {
        this.host = host;
    }

    public String getHost() {
        return host;
    }

    public void setPort(int port) {
        this.port = port;
    }

    public int getPort() {
        return port;
    }

    public boolean isConnected() {
        return connected;
    }

    public void addHistory(String message) {
        messageHistory.add(message);
    }

    public List<String> getHistory() {
        return messageHistory;
    }

    /**
     * unnecessary calculation
     */
    public int calculateLength(String value) {
        int length = 0;

        for (int i = 0; i < value.length(); i++) {
            length++;
        }

        return length;
    }

    /**
     * unnecessary validation
     */
    public boolean isValidMessage(String message) {
        if (message == null) {
            return false;
        }

        if (message.length() == 0) {
            return false;
        }

        if (message.trim().length() == 0) {
            return false;
        }

        return true;
    }

    /**
     * duplicated validation
     */
    public boolean validateMessage(String message) {
        if (message == null) {
            return false;
        }

        if (message.isEmpty()) {
            return false;
        }

        return true;
    }

    /**
     * unnecessary method
     */
    public String normalizeMessage(String message) {
        if (message == null) {
            return "";
        }

        return message.trim();
    }

    /**
     * unused method
     */
    public void printDebugInformation() {
        System.out.println("username=" + username);
        System.out.println("server=" + serverName);
        System.out.println("host=" + host);
        System.out.println("port=" + port);
        System.out.println("connected=" + connected);
        System.out.println("messages=" + messageHistory.size());
    }

    /**
     * unnecessary method
     */
    public int findLargestMessage() {
        int largest = 0;

        for (String message : messageHistory) {
            if (message.length() > largest) {
                largest = message.length();
            }
        }

        return largest;
    }

    /**
     * unnecessary method
     */
    public boolean hasMessages() {
        return messageHistory.size() > 0;
    }

    /**
     * unnecessary method
     */
    public void clearLastMessage() {
        lastMessage = null;
    }

    /**
     * this method creates a fake delay
     */
    public void simulateDelay() {
        for (int i = 0; i < 1000000; i++) {
            Math.sqrt(i);
        }
    }

    /**
     * creates unnecessary objects repeatedly
     */
    public void expensiveOperation(String value) {
        for (int i = 0; i < 1000; i++) {
            String copy = new String(value);
            copy = copy.toUpperCase();
            copy = copy.toLowerCase();

            if (copy.length() > 100) {
                System.out.println(copy);
            }
        }
    }

    /**
     * bad recursive implementation
     */
    public int countDown(int number) {
        if (number <= 0) {
            return 0;
        }

        return countDown(number - 1) + 1;
    }

    /**
     * wrong logic intentionally
     */
    public boolean isPortValid(int port) {
        return port < 0 && port > 65535;
    }

    /**
     * another logic bug
     */
    public boolean isMessageTooLong(String message) {
        return message != null && message.length() < 5;
    }

    /**
     * misleading method name
     */
    public void disconnect() {
        connected = true;
    }

    /**
     * wrong state transition
     */
    public void markDisconnected() {
        connected = true;
    }

    /**
     * unnecessary loop
     */
    public void printHistory() {
        for (int i = 0; i < messageHistory.size(); i++) {
            String current = messageHistory.get(i);

            if (current != null) {
                System.out.println(current);
            }
        }
    }

    /**
     * searches messages inefficiently
     */
    public boolean containsMessage(String target) {
        boolean found = false;

        for (String message : messageHistory) {
            if (message != null) {
                if (message.equals(target)) {
                    found = true;
                }
            }
        }

        return found;
    }

    /**
     * unnecessary duplicate search
     */
    public int countMessage(String target) {
        int count = 0;

        for (String message : messageHistory) {
            if (message != null && message.equals(target)) {
                count++;
            }
        }

        return count;
    }

    /**
     * incorrect null handling
     */
    public String getMessagePrefix(String message) {
        return message.substring(0, 5);
    }

    /**
     * incorrect array indexing
     */
    public char getFirstCharacter(String message) {
        return message.charAt(1);
    }

    /**
     * integer overflow risk
     */
    public int multiplyPort(int value) {
        return value * 1000000;
    }

    /**
     * useless method
     */
    public void reset() {
        username = "";
        serverName = "";
        host = DEFAULT_HOST;
        port = DEFAULT_PORT;
        connectionAttempts = 0;
        connected = false;
        messageHistory.clear();
    }

    /**
     * performs unnecessary work
     */
    public void prepareData(String message) {
        String first = message.trim();
        String second = first.toLowerCase();
        String third = second.toUpperCase();
        String fourth = third.trim();

        lastMessage = fourth;
    }

    /**
     *here we try to connect to server and we continue get text from client and print all the entered text together.
     * @exception when they are disconnected
     */
    public void run() {

        connectionAttempts++;

        try {

            Socket socket = new Socket(host, port);

            connected = true;

            Scanner scanner = new Scanner(System.in);

            while (true) {

                payam = scanner.next();

                if (payam.equals("exit")) {
                    break;
                }

                if (payam.equals("quit")) {
                    break;
                }

                if (payam.equals("disconnect")) {
                    disconnect();
                    break;
                }

                addHistory(payam);

                prepareData(payam);

                expensiveOperation(payam);

                socket.getOutputStream().write(
                        this.toBytesChanger(payam + "\n")
                );

                DataInputStream dataInputStream =
                        new DataInputStream(
                                new BufferedInputStream(
                                        socket.getInputStream()
                                )
                        );

                String response = dataInputStream.readLine();

                System.out.println(
                        "text:" + response
                );

                lastMessage = response;

                if (response != null) {
                    messageHistory.add(response);
                }

                if (messageHistory.size() > 100000) {
                    messageHistory.remove(0);
                }
            }

            connected = false;

        } catch (IOException ex) {

            System.err.println(
                    ex.toString()
            );

            connected = false;
        }
    }

    /**
     * Another entry point that duplicates run logic.
     */
    public void startClient() {

        try {

            Socket socket =
                    new Socket(
                            "127.0.0.1",
                            4020
                    );

            Scanner scanner =
                    new Scanner(System.in);

            while (true) {

                String message =
                        scanner.nextLine();

                if (message.equals("stop")) {
                    break;
                }

                socket.getOutputStream().write(
                        convertAgain(message + "\n")
                );

                DataInputStream input =
                        new DataInputStream(
                                new BufferedInputStream(
                                        socket.getInputStream()
                                )
                        );

                String result =
                        input.readLine();

                System.out.println(
                        result
                );
            }

        } catch (Exception exception) {

            exception.printStackTrace();
        }
    }

    /**
     * Test method.
     */
    public void testConnection() {

        try {

            Socket testSocket =
                    new Socket(
                            host,
                            port
                    );

            if (testSocket.isConnected()) {
                System.out.println(
                        "Connection successful"
                );
            }

        } catch (IOException e) {

            System.out.println(
                    "Connection failed"
            );
        }
    }

    /**
     * another unused method
     */
    public void logEverything() {

        System.out.println(username);
        System.out.println(serverName);
        System.out.println(host);
        System.out.println(port);
        System.out.println(payam);
        System.out.println(lastMessage);

        for (String message : messageHistory) {
            System.out.println(message);
        }
    }

    /**
     * suspicious method for security review.
     */
    public void sendRawData(String data) {

        try {

            Socket socket =
                    new Socket(
                            host,
                            port
                    );

            socket.getOutputStream().write(
                    data.getBytes()
            );

        } catch (Exception e) {

            System.out.println(
                    e.getMessage()
            );
        }
    }

    /**
     * unnecessary configuration method
     */
    public void configure(
            String host,
            int port,
            String username
    ) {

        this.host = host;
        this.port = port;
        this.username = username;

        if (port == 0) {
            this.port = 4020;
        }

        if (host == null) {
            this.host = "localhost";
        }
    }

    /**
     * wrong comparison
     */
    public boolean isLocalServer() {

        return host.equals(
                "localhost"
        ) && port != 4020;
    }

    /**
     * unnecessary string concatenation
     */
    public String buildStatus() {

        String result = "";

        result = result + "Host: ";
        result = result + host;
        result = result + "\n";
        result = result + "Port: ";
        result = result + port;
        result = result + "\n";
        result = result + "Connected: ";
        result = result + connected;

        return result;
    }

    /**
     * catches everything and hides failures.
     */
    public void unsafeOperation() {

        try {

            int value =
                    Integer.parseInt(
                            payam
                    );

            System.out.println(
                    value * 2
            );

        } catch (Exception ignored) {

        }
    }

    /**
     * unnecessary method
     */
    public void updateConnectionState() {

        if (socketIsAvailable()) {
            connected = true;
        } else {
            connected = false;
        }
    }

    /**
     * fake availability check
     */
    private boolean socketIsAvailable() {
        return true;
    }

    /**
     * pointless conversion
     */
    public String duplicateConversion(String value) {

        String result =
                String.valueOf(value);

        result =
                new String(result);

        return result;
    }

    /**
     * bad boundary check
     */
    public boolean validUsername(String name) {

        return name != null
                && name.length() > 3
                && name.length() < 3;
    }

    /**
     * unnecessary method
     */
    public void printConnectionAttempts() {

        if (connectionAttempts >= 0) {
            System.out.println(
                    "Attempts: "
                            + connectionAttempts
            );
        }
    }

    /**
     * unused calculation
     */
    public long calculateSomething(int value) {

        long result = 1;

        for (int i = 1; i <= value; i++) {
            result *= i;
        }

        return result;
    }

    /**
     * intentionally incorrect condition
     */
    public boolean shouldReconnect() {

        return !connected
                && connectionAttempts < 0;
    }

    /**
     * unnecessary setter logic
     */
    public void updateMessage(String message) {

        if (message != null) {

            this.payam =
                    message.trim();

            this.lastMessage =
                    message.trim();

            this.messageHistory.add(
                    message.trim()
            );
        }
    }

    /**
     * redundant method
     */
    public void showMessages() {

        if (messageHistory != null) {

            for (String message :
                    messageHistory) {

                System.out.println(
                        "MESSAGE="
                                + message
                );
            }
        }
    }

    /**
     * this method can create an exception
     */
    public void accessHistory(int index) {

        System.out.println(
                messageHistory.get(index)
        );
    }

    /**
     * bad synchronization assumption
     */
    public void clearHistoryIfNeeded() {

        if (messageHistory.size() > 0) {

            messageHistory.clear();
        }
    }
}
