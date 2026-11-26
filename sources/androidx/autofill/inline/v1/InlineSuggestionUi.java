package androidx.autofill.inline.v1;

import android.app.PendingIntent;
import android.app.slice.Slice;
import android.app.slice.Slice$Builder;
import android.app.slice.SliceItem;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Icon;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Log;
import android.view.ContextThemeWrapper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.autofill.R;
import androidx.autofill.inline.UiVersions;
import androidx.autofill.inline.common.BundledStyle;
import androidx.autofill.inline.common.ImageViewStyle;
import androidx.autofill.inline.common.SlicedContent;
import androidx.autofill.inline.common.TextViewStyle;
import androidx.autofill.inline.common.ViewStyle;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class InlineSuggestionUi {
    private static final String TAG = "InlineSuggestionUi";

    public static Content.Builder newContentBuilder(PendingIntent attributionIntent) {
        return new Content.Builder(attributionIntent);
    }

    public static Style.Builder newStyleBuilder() {
        return new Style.Builder();
    }

    public static Content fromSlice(Slice contentSlice) {
        Content content = new Content(contentSlice);
        if (!content.isValid()) {
            Log.w(TAG, "Invalid content for androidx.autofill.inline.ui.version:v1");
            return null;
        }
        return content;
    }

    public static Style fromBundle(Bundle styleBundle) {
        Style style = new Style(styleBundle);
        if (!style.isValid()) {
            Log.w(TAG, "Invalid style for androidx.autofill.inline.ui.version:v1");
            return null;
        }
        return style;
    }

    public static View render(Context context, Content content, Style style) {
        LayoutInflater inflater = LayoutInflater.from(getDefaultContextThemeWrapper(context));
        ViewGroup suggestionView = (ViewGroup) inflater.inflate(R.layout.autofill_inline_suggestion, (ViewGroup) null);
        ImageView startIconView = (ImageView) suggestionView.findViewById(R.id.autofill_inline_suggestion_start_icon);
        TextView titleView = (TextView) suggestionView.findViewById(R.id.autofill_inline_suggestion_title);
        TextView subtitleView = (TextView) suggestionView.findViewById(R.id.autofill_inline_suggestion_subtitle);
        ImageView endIconView = (ImageView) suggestionView.findViewById(R.id.autofill_inline_suggestion_end_icon);
        CharSequence title = content.getTitle();
        if (title != null) {
            titleView.setText(title);
            titleView.setVisibility(0);
        }
        CharSequence subtitle = content.getSubtitle();
        if (subtitle != null) {
            subtitleView.setText(subtitle);
            subtitleView.setVisibility(0);
        }
        Icon startIcon = content.getStartIcon();
        if (startIcon != null) {
            startIconView.setImageIcon(startIcon);
            startIconView.setVisibility(0);
        }
        Icon endIcon = content.getEndIcon();
        if (endIcon != null) {
            endIconView.setImageIcon(endIcon);
            endIconView.setVisibility(0);
        }
        CharSequence contentDescription = content.getContentDescription();
        if (!TextUtils.isEmpty(contentDescription)) {
            suggestionView.setContentDescription(contentDescription);
        }
        if (style.isValid()) {
            if (content.isSingleIconOnly()) {
                style.applyStyle(suggestionView, startIconView);
            } else {
                style.applyStyle(suggestionView, startIconView, titleView, subtitleView, endIconView);
            }
        }
        return suggestionView;
    }

    public static PendingIntent getAttributionIntent(Content content) {
        return content.getAttributionIntent();
    }

    private static Context getDefaultContextThemeWrapper(Context context) {
        Resources.Theme theme = context.getResources().newTheme();
        theme.applyStyle(R.style.Theme_AutofillInlineSuggestion, true);
        return new ContextThemeWrapper(context, theme);
    }

    private InlineSuggestionUi() {
    }

    public static final class Style extends BundledStyle implements UiVersions.Style {
        private static final String KEY_CHIP_STYLE = "chip_style";
        private static final String KEY_END_ICON_STYLE = "end_icon_style";
        private static final String KEY_LAYOUT_DIRECTION = "layout_direction";
        private static final String KEY_SINGLE_ICON_CHIP_ICON_STYLE = "single_icon_chip_icon_style";
        private static final String KEY_SINGLE_ICON_CHIP_STYLE = "single_icon_chip_style";
        private static final String KEY_START_ICON_STYLE = "start_icon_style";
        private static final String KEY_STYLE_V1 = "style_v1";
        private static final String KEY_SUBTITLE_STYLE = "subtitle_style";
        private static final String KEY_TITLE_STYLE = "title_style";

        Style(Bundle bundle) {
            super(bundle);
        }

        @Override // androidx.autofill.inline.common.BundledStyle
        protected String getStyleKey() {
            return KEY_STYLE_V1;
        }

        public void applyStyle(View singleIconChipView, ImageView singleIconView) {
            if (!isValid()) {
                return;
            }
            singleIconChipView.setLayoutDirection(getLayoutDirection());
            if (singleIconView.getVisibility() != 8) {
                ImageViewStyle singleIconViewStyle = getSingleIconChipIconStyle();
                if (singleIconViewStyle == null) {
                    singleIconViewStyle = getStartIconStyle();
                }
                if (singleIconViewStyle != null) {
                    singleIconViewStyle.applyStyleOnImageViewIfValid(singleIconView);
                }
            }
            ViewStyle chipViewStyle = getSingleIconChipStyle();
            if (chipViewStyle == null) {
                chipViewStyle = getChipStyle();
            }
            if (chipViewStyle != null) {
                chipViewStyle.applyStyleOnViewIfValid(singleIconChipView);
            }
        }

        public void applyStyle(View chipView, ImageView startIconView, TextView titleView, TextView subtitleView, ImageView endIconView) {
            ImageViewStyle endIconViewStyle;
            TextViewStyle subtitleStyle;
            TextViewStyle titleStyle;
            ImageViewStyle startIconViewStyle;
            if (!isValid()) {
                return;
            }
            chipView.setLayoutDirection(getLayoutDirection());
            if (startIconView.getVisibility() != 8 && (startIconViewStyle = getStartIconStyle()) != null) {
                startIconViewStyle.applyStyleOnImageViewIfValid(startIconView);
            }
            if (titleView.getVisibility() != 8 && (titleStyle = getTitleStyle()) != null) {
                titleStyle.applyStyleOnTextViewIfValid(titleView);
            }
            if (subtitleView.getVisibility() != 8 && (subtitleStyle = getSubtitleStyle()) != null) {
                subtitleStyle.applyStyleOnTextViewIfValid(subtitleView);
            }
            if (endIconView.getVisibility() != 8 && (endIconViewStyle = getEndIconStyle()) != null) {
                endIconViewStyle.applyStyleOnImageViewIfValid(endIconView);
            }
            ViewStyle chipViewStyle = getChipStyle();
            if (chipViewStyle != null) {
                chipViewStyle.applyStyleOnViewIfValid(chipView);
            }
        }

        @Override // androidx.autofill.inline.UiVersions.Style
        public String getVersion() {
            return UiVersions.INLINE_UI_VERSION_1;
        }

        public int getLayoutDirection() {
            int layoutDirection = this.mBundle.getInt(KEY_LAYOUT_DIRECTION, 0);
            if (layoutDirection != 0 && layoutDirection != 1) {
                return 0;
            }
            return layoutDirection;
        }

        public ViewStyle getChipStyle() {
            Bundle styleBundle = this.mBundle.getBundle(KEY_CHIP_STYLE);
            if (styleBundle == null) {
                return null;
            }
            return new ViewStyle(styleBundle);
        }

        public TextViewStyle getTitleStyle() {
            Bundle styleBundle = this.mBundle.getBundle(KEY_TITLE_STYLE);
            if (styleBundle == null) {
                return null;
            }
            return new TextViewStyle(styleBundle);
        }

        public TextViewStyle getSubtitleStyle() {
            Bundle styleBundle = this.mBundle.getBundle(KEY_SUBTITLE_STYLE);
            if (styleBundle == null) {
                return null;
            }
            return new TextViewStyle(styleBundle);
        }

        public ImageViewStyle getStartIconStyle() {
            Bundle styleBundle = this.mBundle.getBundle(KEY_START_ICON_STYLE);
            if (styleBundle == null) {
                return null;
            }
            return new ImageViewStyle(styleBundle);
        }

        public ImageViewStyle getEndIconStyle() {
            Bundle styleBundle = this.mBundle.getBundle(KEY_END_ICON_STYLE);
            if (styleBundle == null) {
                return null;
            }
            return new ImageViewStyle(styleBundle);
        }

        public ViewStyle getSingleIconChipStyle() {
            Bundle styleBundle = this.mBundle.getBundle(KEY_SINGLE_ICON_CHIP_STYLE);
            if (styleBundle == null) {
                return null;
            }
            return new ViewStyle(styleBundle);
        }

        public ImageViewStyle getSingleIconChipIconStyle() {
            Bundle styleBundle = this.mBundle.getBundle(KEY_SINGLE_ICON_CHIP_ICON_STYLE);
            if (styleBundle == null) {
                return null;
            }
            return new ImageViewStyle(styleBundle);
        }

        public static final class Builder extends BundledStyle.Builder<Style> {
            Builder() {
                super(Style.KEY_STYLE_V1);
            }

            public Builder setLayoutDirection(int layoutDirection) {
                this.mBundle.putInt(Style.KEY_LAYOUT_DIRECTION, layoutDirection);
                return this;
            }

            public Builder setChipStyle(ViewStyle chipStyle) {
                chipStyle.assertIsValid();
                this.mBundle.putBundle(Style.KEY_CHIP_STYLE, chipStyle.getBundle());
                return this;
            }

            public Builder setTitleStyle(TextViewStyle titleStyle) {
                titleStyle.assertIsValid();
                this.mBundle.putBundle(Style.KEY_TITLE_STYLE, titleStyle.getBundle());
                return this;
            }

            public Builder setSubtitleStyle(TextViewStyle subtitleStyle) {
                subtitleStyle.assertIsValid();
                this.mBundle.putBundle(Style.KEY_SUBTITLE_STYLE, subtitleStyle.getBundle());
                return this;
            }

            public Builder setStartIconStyle(ImageViewStyle startIconStyle) {
                startIconStyle.assertIsValid();
                this.mBundle.putBundle(Style.KEY_START_ICON_STYLE, startIconStyle.getBundle());
                return this;
            }

            public Builder setEndIconStyle(ImageViewStyle endIconStyle) {
                endIconStyle.assertIsValid();
                this.mBundle.putBundle(Style.KEY_END_ICON_STYLE, endIconStyle.getBundle());
                return this;
            }

            public Builder setSingleIconChipStyle(ViewStyle chipStyle) {
                chipStyle.assertIsValid();
                this.mBundle.putBundle(Style.KEY_SINGLE_ICON_CHIP_STYLE, chipStyle.getBundle());
                return this;
            }

            public Builder setSingleIconChipIconStyle(ImageViewStyle iconStyle) {
                iconStyle.assertIsValid();
                this.mBundle.putBundle(Style.KEY_SINGLE_ICON_CHIP_ICON_STYLE, iconStyle.getBundle());
                return this;
            }

            @Override // androidx.autofill.inline.common.BundledStyle.Builder
            public Style build() {
                return new Style(this.mBundle);
            }
        }
    }

    public static final class Content extends SlicedContent {
        static final String HINT_INLINE_ATTRIBUTION_INTENT = "inline_attribution";
        static final String HINT_INLINE_CONTENT_DESCRIPTION = "inline_content_description";
        static final String HINT_INLINE_END_ICON = "inline_end_icon";
        static final String HINT_INLINE_START_ICON = "inline_start_icon";
        static final String HINT_INLINE_SUBTITLE = "inline_subtitle";
        static final String HINT_INLINE_TITLE = "inline_title";
        private PendingIntent mAttributionIntent;
        private CharSequence mContentDescription;
        private Icon mEndIcon;
        private Icon mStartIcon;
        private CharSequence mSubtitle;
        private CharSequence mTitle;

        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        /* JADX WARN: Code duplicated, block: B:29:0x0062  */
        Content(Slice slice) {
            super(slice);
            for (SliceItem sliceItem : slice.getItems()) {
                String itemType = itemType(sliceItem);
                if (itemType != null) {
                    switch (itemType) {
                        case "inline_title":
                            this.mTitle = sliceItem.getText().toString();
                            break;
                        case "inline_subtitle":
                            this.mSubtitle = sliceItem.getText().toString();
                            break;
                        case "inline_start_icon":
                            this.mStartIcon = sliceItem.getIcon();
                            break;
                        case "inline_end_icon":
                            this.mEndIcon = sliceItem.getIcon();
                            break;
                        case "inline_attribution":
                            this.mAttributionIntent = sliceItem.getAction();
                            break;
                        case "inline_content_description":
                            this.mContentDescription = sliceItem.getText();
                            break;
                    }
                }
            }
        }

        boolean isSingleIconOnly() {
            return this.mStartIcon != null && this.mTitle == null && this.mSubtitle == null && this.mEndIcon == null;
        }

        public CharSequence getTitle() {
            return this.mTitle;
        }

        public CharSequence getSubtitle() {
            return this.mSubtitle;
        }

        public Icon getStartIcon() {
            return this.mStartIcon;
        }

        public Icon getEndIcon() {
            return this.mEndIcon;
        }

        public CharSequence getContentDescription() {
            return this.mContentDescription;
        }

        @Override // androidx.autofill.inline.common.SlicedContent
        public PendingIntent getAttributionIntent() {
            return this.mAttributionIntent;
        }

        @Override // androidx.autofill.inline.common.SlicedContent
        public boolean isValid() {
            return UiVersions.INLINE_UI_VERSION_1.equals(SlicedContent.getVersion(this.mSlice));
        }

        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        /* JADX WARN: Code duplicated, block: B:14:0x002b  */
        /* JADX WARN: Code duplicated, block: B:44:0x0097 A[RETURN] */
        private static String itemType(SliceItem sliceItem) {
            switch (sliceItem.getFormat()) {
                case "image":
                    if (sliceItem.getIcon() == null) {
                        return null;
                    }
                    if (sliceItem.getHints().contains(HINT_INLINE_START_ICON)) {
                        return HINT_INLINE_START_ICON;
                    }
                    if (sliceItem.getHints().contains(HINT_INLINE_END_ICON)) {
                        return HINT_INLINE_END_ICON;
                    }
                    return null;
                case "text":
                    if (TextUtils.isEmpty(sliceItem.getText())) {
                        return null;
                    }
                    if (sliceItem.getHints().contains(HINT_INLINE_TITLE)) {
                        return HINT_INLINE_TITLE;
                    }
                    if (sliceItem.getHints().contains(HINT_INLINE_SUBTITLE)) {
                        return HINT_INLINE_SUBTITLE;
                    }
                    if (sliceItem.getHints().contains(HINT_INLINE_CONTENT_DESCRIPTION)) {
                        return HINT_INLINE_CONTENT_DESCRIPTION;
                    }
                    return null;
                case "action":
                    if (sliceItem.getAction() == null || !sliceItem.getHints().contains(HINT_INLINE_ATTRIBUTION_INTENT)) {
                        return null;
                    }
                    return HINT_INLINE_ATTRIBUTION_INTENT;
                default:
                    return null;
            }
        }

        public static final class Builder extends SlicedContent.Builder<Content> {
            private final PendingIntent mAttributionIntent;
            private CharSequence mContentDescription;
            private Icon mEndIcon;
            private List<String> mHints;
            private Icon mStartIcon;
            private CharSequence mSubtitle;
            private CharSequence mTitle;

            Builder(PendingIntent attributionIntent) {
                super(UiVersions.INLINE_UI_VERSION_1);
                this.mAttributionIntent = attributionIntent;
            }

            public Builder setTitle(CharSequence title) {
                this.mTitle = title;
                return this;
            }

            public Builder setSubtitle(CharSequence subtitle) {
                this.mSubtitle = subtitle;
                return this;
            }

            public Builder setStartIcon(Icon startIcon) {
                this.mStartIcon = startIcon;
                return this;
            }

            public Builder setEndIcon(Icon endIcon) {
                this.mEndIcon = endIcon;
                return this;
            }

            public Builder setContentDescription(CharSequence contentDescription) {
                this.mContentDescription = contentDescription;
                return this;
            }

            public Builder setHints(List<String> hints) {
                this.mHints = hints;
                return this;
            }

            @Override // androidx.autofill.inline.common.SlicedContent.Builder
            public Content build() {
                if (this.mTitle == null && this.mStartIcon == null && this.mEndIcon == null && this.mSubtitle == null) {
                    throw new IllegalStateException("Title, subtitle, start icon, end icon are all null. Please set value for at least one of them");
                }
                if (this.mTitle == null && this.mSubtitle != null) {
                    throw new IllegalStateException("Cannot set the subtitle without setting the title.");
                }
                if (this.mAttributionIntent == null) {
                    throw new IllegalStateException("Attribution intent cannot be null.");
                }
                if (this.mStartIcon != null) {
                    this.mSliceBuilder.addIcon(this.mStartIcon, null, Collections.singletonList(Content.HINT_INLINE_START_ICON));
                }
                if (this.mTitle != null) {
                    this.mSliceBuilder.addText(this.mTitle, null, Collections.singletonList(Content.HINT_INLINE_TITLE));
                }
                if (this.mSubtitle != null) {
                    this.mSliceBuilder.addText(this.mSubtitle, null, Collections.singletonList(Content.HINT_INLINE_SUBTITLE));
                }
                if (this.mEndIcon != null) {
                    this.mSliceBuilder.addIcon(this.mEndIcon, null, Collections.singletonList(Content.HINT_INLINE_END_ICON));
                }
                if (this.mAttributionIntent != null) {
                    this.mSliceBuilder.addAction(this.mAttributionIntent, new Slice$Builder(this.mSliceBuilder).addHints(Collections.singletonList(Content.HINT_INLINE_ATTRIBUTION_INTENT)).build(), null);
                }
                if (this.mContentDescription != null) {
                    this.mSliceBuilder.addText(this.mContentDescription, null, Collections.singletonList(Content.HINT_INLINE_CONTENT_DESCRIPTION));
                }
                if (this.mHints != null) {
                    this.mSliceBuilder.addHints(this.mHints);
                }
                return new Content(this.mSliceBuilder.build());
            }
        }
    }
}
