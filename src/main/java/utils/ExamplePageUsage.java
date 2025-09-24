package utils;

import base.BasePage;
import com.codeborne.selenide.SelenideElement;
import utils.Timeouts;

import java.time.Duration;

import static com.codeborne.selenide.Selenide.$;

/**
 * Этот класс не участвует в тестах
 * Используется только как справочник по действиям из BasePage
 * Примеры сгруппированы по тем же блокам что и в BasePage
 */
public class ExamplePageUsage extends BasePage {

    public void exampleUsage() {
        // элементы для примеров
        SelenideElement button = $("#submit");
        SelenideElement emailInput = $("#email");
        SelenideElement dynamicText = $(".status");
        SelenideElement scrollTarget = $("#go-down");
        SelenideElement popup = $("#popup");
        SelenideElement loader = $("#loader");
        SelenideElement select = $("#dropdown");
        SelenideElement checkbox = $("#agree");
        SelenideElement radio = $("#option1");
        SelenideElement fileInput = $("#file");
        SelenideElement source = $("#drag-source");
        SelenideElement target = $("#drop-target");

        // базовые клики и ввод
        click(button);
        click(button, Timeouts.LONG);
        doubleClick(button);
        jsClick(button);
        hover(button);
        setValue(emailInput, "test@example.com");
        setValue(emailInput, "with timeout", Timeouts.SHORT);
        clearAndSetValue(emailInput, "clear and type");
        pressEnter(emailInput);

        // ожидания проверки получение данных
        shouldBeVisible(popup);
        shouldBeClickable(button);
        waitForText(dynamicText, "успешно");
        waitForAttribute(button, "disabled", "true");
        waitUntilHidden(loader);
        String text = getText(dynamicText);
        String value = getValue(emailInput);
        String cls = getAttribute(button, "class");
        boolean visible = isVisible(emailInput);
        boolean displayed = isDisplayed(button);

        // скролл позиционирование
        scrollToAndClick(scrollTarget);
        scrollToAndClick(scrollTarget, Timeouts.LONG);
        scrollToTop();
        scrollToBottom();
        scrollIntoView(scrollTarget);

        // выпадающие списки чекбоксы радио
        selectByText(select, "Option 1");
        selectByValue(select, "val2");
        selectByIndex(select, 2);
        setChecked(checkbox, true);
        selectRadio(radio);

        // загрузка файлов
        uploadFile(fileInput, "/absolute/path/to/file.txt");

        // надежные операции ретраи
        safeClick(button);
        retryClick(button, 3, Duration.ofSeconds(1));

        // страница js сеть
        waitForPageToLoad();
        waitForAjaxQuiet();

        // actions api
        dragAndDropTo(source, target);
        mouseWheel(scrollTarget, -1);
        moveTo(button);

        // мелочи утилиты
        selectAll(emailInput);
        sleep(Duration.ofMillis(500));
    }
}
