package base;

import com.codeborne.selenide.Condition;
import com.codeborne.selenide.SelenideElement;
import org.openqa.selenium.Keys;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.Select;
import utils.Timeouts;

import java.time.Duration;

import static com.codeborne.selenide.Selenide.actions;
import static com.codeborne.selenide.Selenide.executeJavaScript;

/**
 * Базовый класс для всех страниц. Общие действия и ожидания.
 */
public abstract class BasePage {

    //  Базовые клики и ввод

    /** Клик по элементу с дефолтным таймаутом */
    protected void click(SelenideElement element) {
        shouldBeClickable(element);
        element.click();
    }

    /** Клик по элементу с кастомным таймаутом */
    protected void click(SelenideElement element, Duration timeout) {
        element.shouldBe(Condition.visible, timeout)
                .shouldBe(Condition.enabled, timeout)
                .click();
    }

    /** Двойной клик */
    protected void doubleClick(SelenideElement element) {
        element.shouldBe(Condition.visible, Timeouts.DEFAULT).doubleClick();
    }

    /** Клик через JS (на случай перекрытий/анимаций) */
    protected void jsClick(SelenideElement element) {
        element.shouldBe(Condition.exist, Timeouts.DEFAULT);
        executeJavaScript("arguments[0].click();", element);
    }

    /** Наведение курсора */
    protected void hover(SelenideElement element) {
        element.shouldBe(Condition.visible, Timeouts.DEFAULT).hover();
    }

    /** Ввод значения в поле (дефолтный таймаут) */
    public void setValue(SelenideElement element, String value) {
        element.shouldBe(Condition.visible, Timeouts.DEFAULT).setValue(value);
    }

    /** Ввод значения в поле (кастомный таймаут) */
    public void setValue(SelenideElement element, String value, Duration timeout) {
        element.shouldBe(Condition.visible, timeout).setValue(value);
    }

    /** Очистка и ввод (надежная очистка через Ctrl+A + Delete) */
    public void clearAndSetValue(SelenideElement element, String value) {
        SelenideElement el = element.shouldBe(Condition.visible, Timeouts.DEFAULT);
        el.sendKeys(Keys.chord(Keys.CONTROL, "a"), Keys.DELETE);
        el.setValue(value);
    }

    /** Нажать Enter на элементе */
    public void pressEnter(SelenideElement element) {
        element.shouldBe(Condition.visible, Timeouts.DEFAULT).sendKeys(Keys.ENTER);
    }

    //  Ожидания/проверки/получение данных

    /** Ожидание: элемент видим */
    protected void shouldBeVisible(SelenideElement element) {
        element.shouldBe(Condition.visible, Timeouts.DEFAULT);
    }

    /** Ожидание: элемент кликабелен (видим и enabled) */
    protected void shouldBeClickable(SelenideElement element) {
        element.shouldBe(Condition.visible, Timeouts.DEFAULT)
                .shouldBe(Condition.enabled, Timeouts.DEFAULT);
    }

    /** Ожидание появления текста в элементе */
    public void waitForText(SelenideElement element, String text) {
        element.shouldHave(Condition.text(text), Timeouts.DEFAULT);
    }

    /** Ожидание наличия атрибута со значением */
    public void waitForAttribute(SelenideElement element, String attribute, String value) {
        element.shouldHave(Condition.attribute(attribute, value), Timeouts.DEFAULT);
    }

    /** Ждать, пока элемент исчезнет (useful для лоадеров, тоастов) */
    public void waitUntilHidden(SelenideElement element) {
        element.shouldNotBe(Condition.visible, Timeouts.DEFAULT);
    }

    /** Текст с ожиданием видимости */
    public String getText(SelenideElement element) {
        return element.shouldBe(Condition.visible, Timeouts.DEFAULT).getText();
    }

    /** Получиь value=... (для input/select) */
    public String getValue(SelenideElement element) {
        return element.shouldBe(Condition.exist, Timeouts.DEFAULT).getValue();
    }

    /** Получить атрибут */
    public String getAttribute(SelenideElement element, String name) {
        return element.shouldBe(Condition.exist, Timeouts.DEFAULT).getAttribute(name);
    }

    /** Видим ли элемент (быстрая проверка без ожидания) */
    public boolean isVisible(SelenideElement element) {
        return element.is(Condition.visible);
    }

    /** Элемент существует и отображается (exists + isDisplayed()) */
    public boolean isDisplayed(SelenideElement element) {
        return element.exists() && element.isDisplayed();
    }

    //  Скролл/позиционирование

    /** Скролл к элементу по центру и клик (дефолтный таймаут) */
    public static void scrollToAndClick(SelenideElement element) {
        executeJavaScript("arguments[0].scrollIntoView({block:'center', inline:'nearest'});", element);
        element.shouldBe(Condition.visible, Timeouts.DEFAULT).click();
    }

    /** Скролл к элементу по центру и клик (кастомный таймаут) */
    public static void scrollToAndClick(SelenideElement element, Duration timeout) {
        executeJavaScript("arguments[0].scrollIntoView({block:'center', inline:'nearest'});", element);
        element.shouldBe(Condition.visible, timeout).click();
    }

    /** Явный скролл по странице */
    public void scrollToTop() {
        executeJavaScript("window.scrollTo(0, 0);");
    }

    public void scrollToBottom() {
        executeJavaScript("window.scrollTo(0, document.body.scrollHeight);");
    }

    /** Аккуратный скролл к элементу (без клика) */
    public void scrollIntoView(SelenideElement element) {
        executeJavaScript("arguments[0].scrollIntoView({block:'center', inline:'nearest'});", element);
    }

    // Выпадающие списки / чекбоксы / радио

    /** Select: по видимому тексту */
    public void selectByText(SelenideElement selectElement, String text) {
        shouldBeVisible(selectElement);
        new Select(selectElement).selectByVisibleText(text);
    }

    /** Select: по value */
    public void selectByValue(SelenideElement selectElement, String value) {
        shouldBeVisible(selectElement);
        new Select(selectElement).selectByValue(value);
    }

    /** Select: по индексу */
    public void selectByIndex(SelenideElement selectElement, int index) {
        shouldBeVisible(selectElement);
        new Select(selectElement).selectByIndex(index);
    }

    /** Проставить чекбокс по булю */
    public void setChecked(SelenideElement checkbox, boolean checked) {
        shouldBeVisible(checkbox);
        if (checkbox.isSelected() != checked) {
            checkbox.click();
        }
    }

    /** Клик по радио, если ещё не выбран */
    public void selectRadio(SelenideElement radio) {
        shouldBeVisible(radio);
        if (!radio.isSelected()) {
            radio.click();
        }
    }

    //  Загрузка файлов

    /** upload для input[type=file]. */
    public void uploadFile(SelenideElement fileInput, String absolutePath) {
        fileInput.shouldBe(Condition.exist, Timeouts.DEFAULT).uploadFile(new java.io.File(absolutePath));
    }

    //  Надёжные операции / ретраи

    /**
     * Безопасный клик с одной попыткой “нормального” клика, затем скролл+клик, затем JS-клик
     * Полезно против InterceptedClickException и пр.
     */
    public void safeClick(SelenideElement element) {
        try {
            click(element);
        } catch (Throwable ignored) {
            try {
                scrollIntoView(element);
                click(element);
            } catch (Throwable ignored2) {
                jsClick(element);
            }
        }
    }

    /**
     * Ретраевый клик N раз с паузой
     */
    public void retryClick(SelenideElement element, int attempts, Duration sleep) {
        RuntimeException last = null;
        for (int i = 0; i < Math.max(1, attempts); i++) {
            try {
                safeClick(element);
                return;
            } catch (RuntimeException e) {
                last = e;
                sleep(sleep);
            }
        }
        throw last;
    }

    //  Страница/JS/сеть

    /** Ждать полной загрузки документа (document.readyState == 'complete'). */
    public void waitForPageToLoad() {
        long deadline = System.currentTimeMillis() + Timeouts.DEFAULT.toMillis();
        while (System.currentTimeMillis() < deadline) {
            Object state = executeJavaScript("return document.readyState");
            if ("complete".equals(String.valueOf(state))) {
                return;
            }
            sleep(Duration.ofMillis(100));
        }
        // Не бросаем исключение намеренно — иногда приложения SPA не переходят в complete.
    }

    /** Ждать, пока jQuery-запросы завершатся (если jQuery есть на странице) */
    public void waitForAjaxQuiet() {
        long deadline = System.currentTimeMillis() + Timeouts.DEFAULT.toMillis();
        while (System.currentTimeMillis() < deadline) {
            Boolean jqueryDefined = executeBoolean("return (typeof jQuery !== 'undefined');");
            if (!Boolean.TRUE.equals(jqueryDefined)) return; // jQuery нет — выходим
            Boolean idle = executeBoolean("return jQuery.active === 0;");
            if (Boolean.TRUE.equals(idle)) return;
            sleep(Duration.ofMillis(100));
        }
    }

    /** Удобный helper для boolean-JS */
    private Boolean executeBoolean(String script) {
        Object result = executeJavaScript(script);
        return result instanceof Boolean ? (Boolean) result : Boolean.valueOf(String.valueOf(result));
    }

    //  Actions API (drag, key, т.п.)

    /** Перетащить элемент на элемент */
    public void dragAndDropTo(SelenideElement source, SelenideElement target) {
        shouldBeVisible(source);
        shouldBeVisible(target);
        actions().dragAndDrop(source, target).perform();
    }

    /** Прокрутка колёсиком (плюс/минус — направление) */
    public void mouseWheel(SelenideElement element, int deltaY) {
        shouldBeVisible(element);
        Actions a = actions();
        a.moveToElement(element).sendKeys(deltaY < 0 ? Keys.PAGE_UP : Keys.PAGE_DOWN).perform();
    }

    //  Мелочи/утилиты

    /** Точное наведение Actions (когда .hover() недостаточно) */
    public void moveTo(SelenideElement element) {
        shouldBeVisible(element);
        actions().moveToElement(element).perform();
    }

    /** Кейборд: Ctrl+A (Select All) */
    public void selectAll(SelenideElement element) {
        element.shouldBe(Condition.visible, Timeouts.DEFAULT)
                .sendKeys(Keys.chord(Keys.CONTROL, "a"));
    }

    /** Сон-утилита */
    protected void sleep(Duration duration) {
        try {
            Thread.sleep(Math.max(0, duration.toMillis()));
        } catch (InterruptedException ignored) {
            Thread.currentThread().interrupt();
        }
    }
}
