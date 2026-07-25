package com.chat.statelayout

import android.content.Context
import androidx.annotation.StringRes

/**
 * StateLayout 默认文案配置。
 *
 * 外部可以在 Application 初始化时调用 [setDefault]，把文案资源指向业务自己的多语言 string。
 */
data class StateLayoutTexts @JvmOverloads constructor(
    @StringRes val loadingTextRes: Int = R.string.state_layout_loading,
    @StringRes val emptyTextRes: Int = R.string.state_layout_empty,
    @StringRes val errorTextRes: Int = R.string.state_layout_error,
    @StringRes val retryTextRes: Int = R.string.state_layout_retry,
    @StringRes val singleChildErrorRes: Int = R.string.state_layout_single_child_error,
    @StringRes val viewNotAttachedErrorRes: Int = R.string.state_layout_view_not_attached_error,
    @StringRes val activityContentMissingErrorRes: Int =
        R.string.state_layout_activity_content_missing_error,
) {

    fun getLoadingText(context: Context): CharSequence = context.getText(loadingTextRes)

    fun getEmptyText(context: Context): CharSequence = context.getText(emptyTextRes)

    fun getErrorText(context: Context): CharSequence = context.getText(errorTextRes)

    fun getRetryText(context: Context): CharSequence = context.getText(retryTextRes)

    fun getSingleChildError(context: Context): String = context.getString(singleChildErrorRes)

    fun getViewNotAttachedError(context: Context): String =
        context.getString(viewNotAttachedErrorRes)

    fun getActivityContentMissingError(context: Context): String =
        context.getString(activityContentMissingErrorRes)

    companion object {
        @Volatile
        private var defaultTexts: StateLayoutTexts = StateLayoutTexts()

        @JvmStatic
        fun getDefault(): StateLayoutTexts = defaultTexts

        @JvmStatic
        fun setDefault(texts: StateLayoutTexts) {
            defaultTexts = texts
        }

        @JvmStatic
        fun resetDefault() {
            defaultTexts = StateLayoutTexts()
        }
    }
}
