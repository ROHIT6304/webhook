@Component
@RequiredArgsConstructor
public class WebhookStartupRunner implements CommandLineRunner {

    private final RestTemplate restTemplate;

    private final String GENERATE_URL =
            "https://bfhldevapigw.healthrx.co.in/hiring/generateWebhook/JAVA";

    private final String REG_NO = "REG12347"; // ✅ Replace with YOUR real regNo

    @Override
    public void run(String... args) {

        System.out.println("🚀 Webhook Startup Process Started...");

        WebhookRequest request = new WebhookRequest(
                "John Doe",
                REG_NO,
                "john@example.com"
        );

        ResponseEntity<WebhookResponse> response =
                restTemplate.postForEntity(GENERATE_URL, request, WebhookResponse.class);

        WebhookResponse webhookData = response.getBody();

        String webhookUrl = webhookData.getWebhook();
        String token = webhookData.getAccessToken();

        System.out.println("✅ Webhook Received");
        System.out.println("✅ JWT Token Received");

        int lastDigit = Character.getNumericValue(REG_NO.charAt(REG_NO.length() - 1));

        String finalSQL;

        if (lastDigit % 2 == 0) {
            finalSQL = solveQuestion2();  // EVEN
        } else {
            finalSQL = solveQuestion1();  // ODD
        }

        submitFinalQuery(webhookUrl, token, finalSQL);

        System.out.println("🎯 FINAL SUBMISSION SENT SUCCESSFULLY");
    }

    private void submitFinalQuery(String url, String token, String finalQuery) {

        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);
        headers.set("Authorization", token);

        // ❌❌❌ API PAYLOAD ERROR INTRODUCED HERE
        // Sending NULL instead of actual SQL query
        FinalQueryRequest body = new FinalQueryRequest(null);  // ❌ INVALID REQUEST BODY

        HttpEntity<FinalQueryRequest> entity = new HttpEntity<>(body, headers);

        restTemplate.postForEntity(url, entity, String.class);
    }

    // ✅ PLACEHOLDER SQL (WILL NEVER REACH API PROPERLY DUE TO ERROR)
    private String solveQuestion1() {
        return "SELECT 'SQL question not provided in task instructions' AS message;";
    }

    private String solveQuestion2() {
        return "SELECT 'SQL question not provided in task instructions' AS message;";
    }
}
