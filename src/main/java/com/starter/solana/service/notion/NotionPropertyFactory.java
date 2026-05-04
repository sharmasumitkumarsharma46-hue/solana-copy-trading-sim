package com.starter.solana.service.notion;

import notion.api.v1.model.common.RichTextType;
import notion.api.v1.model.pages.PageProperty;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;

@Component
public class NotionPropertyFactory {
    
    public PageProperty createTitleProperty(String text) {
        PageProperty property = new PageProperty();
        property.setTitle(List.of(new PageProperty.RichText(
            RichTextType.Text,
            new PageProperty.RichText.Text(text))));
        return property;
    }

    public PageProperty createRichTextProperty(String text) {
        PageProperty property = new PageProperty();
        property.setRichText(List.of(new PageProperty.RichText(
                RichTextType.Text,
                new PageProperty.RichText.Text(text))));
        return property;
    }

    public PageProperty createLongRichTextProperty(String text) {
        PageProperty property = new PageProperty();
        List<PageProperty.RichText> richTextList = new ArrayList<>();

        for (int i = 0; i < text.length(); i += 2000) {
            int endIndex = Math.min(i + 2000, text.length());
            String chunk = text.substring(i, endIndex);

            PageProperty.RichText richText = new PageProperty.RichText(
                    RichTextType.Text,
                    new PageProperty.RichText.Text(chunk)
            );

            richTextList.add(richText);
        }

        property.setRichText(richTextList);
        return property;
    }
    
    public PageProperty createRelationProperty(String pageId) {
        PageProperty property = new PageProperty();
        property.setRelation(List.of(new PageProperty.PageReference(pageId)));
        return property;
    }
    
    public PageProperty createNumberProperty(double number) {
        PageProperty property = new PageProperty();
        property.setNumber(number);
        return property;
    }

    public PageProperty createCheckboxProperty(boolean enabled) {
        PageProperty property = new PageProperty();
        property.setCheckbox(enabled);
        return property;
    }

    public PageProperty createUrlProperty(String url) {
        PageProperty property = new PageProperty();
        property.setUrl(url);
        return property;
    }


}