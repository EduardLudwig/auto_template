package tools.googleautorization;

import com.google.api.services.gmail.Gmail;
import com.google.api.services.gmail.model.Message;
import com.google.api.services.gmail.model.MessagePart;
import com.google.api.services.gmail.model.MessagePartBody;
import org.jsoup.Jsoup;
import org.jsoup.nodes.Document;
import org.jsoup.nodes.Element;
import org.jsoup.select.Elements;

import java.io.IOException;
import java.security.GeneralSecurityException;
import java.util.Base64;

public class GmailHelper {
    public static String getLastEmailBody() throws Exception {
        Gmail service = GmailService.getGmailService();
        Message message = GmailService.getLastEmail(service);
        if (message != null) {
            String messageId = message.getId();
            Message fullMessage = service.users().messages().get("me", messageId).setFormat("full").execute();
            String emailBody = getEmailBody(fullMessage);
            return emailBody;
        }
        return null;
    }

    private static String getEmailBody(Message message) {
        // Проверяем основное тело сообщения
        if (message.getPayload().getBody() != null && message.getPayload().getBody().getData() != null) {
            return new String(Base64.getUrlDecoder().decode(message.getPayload().getBody().getData()));
        }

        // Проверяем части сообщения
        if (message.getPayload().getParts() != null) {
            for (MessagePart part : message.getPayload().getParts()) {
                MessagePartBody body = part.getBody();
                if (body != null && body.getData() != null) {
                    return new String(Base64.getUrlDecoder().decode(body.getData()));
                }
            }
        }

        return null;
    }

    public static String extractVerificationCode(String html) {
        Document doc = Jsoup.parse(html);
        Elements elements = doc.select("p:contains(To complete your registration, kindly enter the confirmation code)");
        if (!elements.isEmpty()) {
            Element element = elements.first();
            Element codeElement = element.nextElementSibling();
            if (codeElement != null) {
                return codeElement.text();
            }
        }
        return null;
    }
}
