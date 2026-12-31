package com.pdftron.pdftronflutter;

import android.content.Context;
import android.view.View;

import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;

import com.pdftron.pdftronflutter.helpers.PluginUtils;
import com.pdftron.pdftronflutter.views.DocumentView;

import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;

import io.flutter.plugin.common.BinaryMessenger;
import io.flutter.plugin.common.EventChannel;
import io.flutter.plugin.common.MethodCall;
import io.flutter.plugin.common.MethodChannel;
import io.flutter.plugin.platform.PlatformView;

import static com.pdftron.pdftronflutter.helpers.PluginUtils.EVENT_ANNOTATIONS_SELECTED;
import static com.pdftron.pdftronflutter.helpers.PluginUtils.EVENT_ANNOTATION_CHANGED;
import static com.pdftron.pdftronflutter.helpers.PluginUtils.EVENT_BEHAVIOR_ACTIVATED;
import static com.pdftron.pdftronflutter.helpers.PluginUtils.EVENT_ANNOTATION_MENU_PRESSED;
import static com.pdftron.pdftronflutter.helpers.PluginUtils.EVENT_DOCUMENT_ERROR;
import static com.pdftron.pdftronflutter.helpers.PluginUtils.EVENT_DOCUMENT_LOADED;
import static com.pdftron.pdftronflutter.helpers.PluginUtils.EVENT_EXPORT_ANNOTATION_COMMAND;
import static com.pdftron.pdftronflutter.helpers.PluginUtils.EVENT_EXPORT_BOOKMARK;
import static com.pdftron.pdftronflutter.helpers.PluginUtils.EVENT_FORM_FIELD_VALUE_CHANGED;
import static com.pdftron.pdftronflutter.helpers.PluginUtils.EVENT_LEADING_NAV_BUTTON_PRESSED;
import static com.pdftron.pdftronflutter.helpers.PluginUtils.EVENT_LONG_PRESS_MENU_PRESSED;
import static com.pdftron.pdftronflutter.helpers.PluginUtils.EVENT_PAGE_CHANGED;
import static com.pdftron.pdftronflutter.helpers.PluginUtils.EVENT_SCROLL_CHANGED;
import static com.pdftron.pdftronflutter.helpers.PluginUtils.EVENT_ZOOM_CHANGED;
import static com.pdftron.pdftronflutter.helpers.PluginUtils.EVENT_PAGE_MOVED;
import static com.pdftron.pdftronflutter.helpers.PluginUtils.EVENT_ANNOTATION_TOOLBAR_ITEM_PRESSED;

// Hygen Generated Event Listeners (1)
import static com.pdftron.pdftronflutter.helpers.PluginUtils.EVENT_APP_BAR_BUTTON_PRESSED;

import static com.pdftron.pdftronflutter.helpers.PluginUtils.FUNCTION_OPEN_DOCUMENT;
import static com.pdftron.pdftronflutter.helpers.PluginUtils.FUNCTION_SET_LEADING_NAV_BUTTON_ICON;
import static com.pdftron.pdftronflutter.helpers.PluginUtils.KEY_LEADING_NAV_BUTTON_ICON;

public class FlutterDocumentView implements PlatformView, MethodChannel.MethodCallHandler {

    private final DocumentView documentView;

    private final MethodChannel methodChannel;

    // Event channels use global names, so a stream handler is only cleared on dispose
    // if this view still owns it (a newer view may have replaced it).
    private static final ConcurrentMap<String, FlutterDocumentView> sEventChannelOwners = new ConcurrentHashMap<>();
    private final Map<String, EventChannel> mEventChannels = new HashMap<>();

    private EventChannel track(EventChannel channel, String name) {
        mEventChannels.put(name, channel);
        sEventChannelOwners.put(name, this);
        return channel;
    }

    public FlutterDocumentView(Context context, Context activityContext, BinaryMessenger messenger, int id) {

        registerWith(messenger);
        documentView = new DocumentView(context);

        FragmentManager manager = null;
        if (activityContext instanceof FragmentActivity) {
            manager = ((FragmentActivity) activityContext).getSupportFragmentManager();
        }

        documentView.setSupportFragmentManager(manager);

        methodChannel = new MethodChannel(messenger, "pdftron_flutter/documentview_" + id);
        methodChannel.setMethodCallHandler(this);
    }

    public void registerWith(BinaryMessenger messenger) {

        final EventChannel annotEventChannel = new EventChannel(messenger, EVENT_EXPORT_ANNOTATION_COMMAND);
        track(annotEventChannel, EVENT_EXPORT_ANNOTATION_COMMAND).setStreamHandler(new EventChannel.StreamHandler() {
            @Override
            public void onListen(Object arguments, EventChannel.EventSink emitter) {
                documentView.setExportAnnotationCommandEventEmitter(emitter);
            }

            @Override
            public void onCancel(Object arguments) {
                documentView.setExportAnnotationCommandEventEmitter(null);
            }
        });

        final EventChannel bookmarkEventChannel = new EventChannel(messenger, EVENT_EXPORT_BOOKMARK);
        track(bookmarkEventChannel, EVENT_EXPORT_BOOKMARK).setStreamHandler(new EventChannel.StreamHandler() {
            @Override
            public void onListen(Object arguments, EventChannel.EventSink emitter) {
                documentView.setExportBookmarkEventEmitter(emitter);
            }

            @Override
            public void onCancel(Object arguments) {
                documentView.setExportBookmarkEventEmitter(null);
            }
        });

        final EventChannel documentLoadedEventChannel = new EventChannel(messenger, EVENT_DOCUMENT_LOADED);
        track(documentLoadedEventChannel, EVENT_DOCUMENT_LOADED).setStreamHandler(new EventChannel.StreamHandler() {
            @Override
            public void onListen(Object arguments, EventChannel.EventSink emitter) {
                documentView.setDocumentLoadedEventEmitter(emitter);
            }

            @Override
            public void onCancel(Object arguments) {
                documentView.setDocumentLoadedEventEmitter(null);
            }
        });

        final EventChannel documentErrorEventChannel = new EventChannel(messenger, EVENT_DOCUMENT_ERROR);
        track(documentErrorEventChannel, EVENT_DOCUMENT_ERROR).setStreamHandler(new EventChannel.StreamHandler() {
            @Override
            public void onListen(Object arguments, EventChannel.EventSink emitter) {
                documentView.setDocumentErrorEventEmitter(emitter);
            }

            @Override
            public void onCancel(Object arguments) {
                documentView.setDocumentErrorEventEmitter(null);
            }
        });

        final EventChannel annotationChangedEventChannel = new EventChannel(messenger, EVENT_ANNOTATION_CHANGED);
        track(annotationChangedEventChannel, EVENT_ANNOTATION_CHANGED).setStreamHandler(new EventChannel.StreamHandler() {
            @Override
            public void onListen(Object arguments, EventChannel.EventSink emitter) {
                documentView.setAnnotationChangedEventEmitter(emitter);
            }

            @Override
            public void onCancel(Object arguments) {
                documentView.setAnnotationChangedEventEmitter(null);
            }
        });

        final EventChannel annotationSelectedEventChannel = new EventChannel(messenger, EVENT_ANNOTATIONS_SELECTED);
        track(annotationSelectedEventChannel, EVENT_ANNOTATIONS_SELECTED).setStreamHandler(new EventChannel.StreamHandler() {
            @Override
            public void onListen(Object arguments, EventChannel.EventSink emitter) {
                documentView.setAnnotationsSelectedEventEmitter(emitter);
            }

            @Override
            public void onCancel(Object arguments) {
                documentView.setAnnotationsSelectedEventEmitter(null);
            }
        });

        final EventChannel formFieldValueChangedEventChannel = new EventChannel(messenger, EVENT_FORM_FIELD_VALUE_CHANGED);
        track(formFieldValueChangedEventChannel, EVENT_FORM_FIELD_VALUE_CHANGED).setStreamHandler(new EventChannel.StreamHandler() {
            @Override
            public void onListen(Object arguments, EventChannel.EventSink emitter) {
                documentView.setFormFieldValueChangedEventEmitter(emitter);
            }

            @Override
            public void onCancel(Object arguments) {
                documentView.setFormFieldValueChangedEventEmitter(null);
            }
        });

        final EventChannel behaviorActivatedEventChannel = new EventChannel(messenger, EVENT_BEHAVIOR_ACTIVATED);
        track(behaviorActivatedEventChannel, EVENT_BEHAVIOR_ACTIVATED).setStreamHandler(new EventChannel.StreamHandler() {
            @Override
            public void onListen(Object arguments, EventChannel.EventSink emitter) {
                documentView.setBehaviorActivatedEventEmitter(emitter);
            }

            @Override
            public void onCancel(Object arguments) {
                documentView.setBehaviorActivatedEventEmitter(null);
            }
        });

        final EventChannel longPressMenuPressedEventChannel = new EventChannel(messenger, EVENT_LONG_PRESS_MENU_PRESSED);
        track(longPressMenuPressedEventChannel, EVENT_LONG_PRESS_MENU_PRESSED).setStreamHandler(new EventChannel.StreamHandler() {
            @Override
            public void onListen(Object arguments, EventChannel.EventSink emitter) {
                documentView.setLongPressMenuPressedEventEmitter(emitter);
            }

            @Override
            public void onCancel(Object arguments) {
                documentView.setLongPressMenuPressedEventEmitter(null);
            }
        });

        final EventChannel annotationMenuPressedEventChannel = new EventChannel(messenger, EVENT_ANNOTATION_MENU_PRESSED);
        track(annotationMenuPressedEventChannel, EVENT_ANNOTATION_MENU_PRESSED).setStreamHandler(new EventChannel.StreamHandler() {
            @Override
            public void onListen(Object arguments, EventChannel.EventSink emitter) {
                documentView.setAnnotationMenuPressedEventEmitter(emitter);
            }

            @Override
            public void onCancel(Object arguments) {
                documentView.setAnnotationMenuPressedEventEmitter(null);
            }
        });

        final EventChannel leadingNavButtonPressedEventChannel = new EventChannel(messenger, EVENT_LEADING_NAV_BUTTON_PRESSED);
        track(leadingNavButtonPressedEventChannel, EVENT_LEADING_NAV_BUTTON_PRESSED).setStreamHandler(new EventChannel.StreamHandler() {
            @Override
            public void onListen(Object arguments, EventChannel.EventSink emitter) {
                documentView.setLeadingNavButtonPressedEventEmitter(emitter);
            }

            @Override
            public void onCancel(Object arguments) {
                documentView.setLeadingNavButtonPressedEventEmitter(null);
            }
        });

        final EventChannel pageChangedEventChannel = new EventChannel(messenger, EVENT_PAGE_CHANGED);
        track(pageChangedEventChannel, EVENT_PAGE_CHANGED).setStreamHandler(new EventChannel.StreamHandler() {
            @Override
            public void onListen(Object arguments, EventChannel.EventSink emitter) {
                documentView.setPageChangedEventEmitter(emitter);
            }

            @Override
            public void onCancel(Object arguments) {
                documentView.setPageChangedEventEmitter(null);
            }
        });

        final EventChannel zoomChangedEventChannel = new EventChannel(messenger, EVENT_ZOOM_CHANGED);
        track(zoomChangedEventChannel, EVENT_ZOOM_CHANGED).setStreamHandler(new EventChannel.StreamHandler() {
            @Override
            public void onListen(Object arguments, EventChannel.EventSink emitter) {
                documentView.setZoomChangedEventEmitter(emitter);
            }

            @Override
            public void onCancel(Object arguments) {
                documentView.setZoomChangedEventEmitter(null);
            }
        });

        final EventChannel pageMovedEventChannel = new EventChannel(messenger, EVENT_PAGE_MOVED);
        track(pageMovedEventChannel, EVENT_PAGE_MOVED).setStreamHandler(new EventChannel.StreamHandler() {
            @Override
            public void onListen(Object arguments, EventChannel.EventSink emitter) {
                documentView.setPageMovedEventEmitter(emitter);
            }

            @Override
            public void onCancel(Object arguments) {
                documentView.setPageMovedEventEmitter(null);
            }
        });

        final EventChannel annotationItemToolbarPressedEventChannel = new EventChannel(messenger,
                EVENT_ANNOTATION_TOOLBAR_ITEM_PRESSED);
        track(annotationItemToolbarPressedEventChannel, EVENT_ANNOTATION_TOOLBAR_ITEM_PRESSED).setStreamHandler(new EventChannel.StreamHandler() {
            @Override
            public void onListen(Object arguments, EventChannel.EventSink emitter) {
                documentView.setAnnotationToolbarItemPressedEventEmitter(emitter);
            }

            @Override
            public void onCancel(Object arguments) {
                documentView.setAnnotationToolbarItemPressedEventEmitter(null);
            }
        });

        final EventChannel scrollChangedEventChannel = new EventChannel(messenger, EVENT_SCROLL_CHANGED);
        track(scrollChangedEventChannel, EVENT_SCROLL_CHANGED).setStreamHandler(new EventChannel.StreamHandler() {
            @Override
            public void onListen(Object arguments, EventChannel.EventSink emitter) {
                documentView.setScrollChangedEventEmitter(emitter);
            }

            @Override
            public void onCancel(Object arguments) {
                documentView.setScrollChangedEventEmitter(null);
            }
        });

        // Hygen Generated Event Listeners (2)
        final EventChannel appBarButtonPressedEventChannel = new EventChannel(messenger, EVENT_APP_BAR_BUTTON_PRESSED);
        track(appBarButtonPressedEventChannel, EVENT_APP_BAR_BUTTON_PRESSED).setStreamHandler(new EventChannel.StreamHandler() {
            @Override
            public void onListen(Object arguments, EventChannel.EventSink emitter) {
                documentView.setAppBarButtonPressedEventEmitter(emitter);
            }

            @Override
            public void onCancel(Object arguments) {
                documentView.setAppBarButtonPressedEventEmitter(null);
            }
        });
    }

    @Override
    public void onMethodCall(MethodCall call, MethodChannel.Result result) {
        switch (call.method) {
            case FUNCTION_OPEN_DOCUMENT:
                String document = call.argument("document");
                String password = call.argument("password");
                String config = call.argument("config");
                documentView.openDocument(document, password, config, result);
                break;
            case FUNCTION_SET_LEADING_NAV_BUTTON_ICON: {
                String leadingNavButtonIcon = call.argument(KEY_LEADING_NAV_BUTTON_ICON);
                documentView.setLeadingNavButtonIcon(leadingNavButtonIcon);
                break;
            }
            default:
                PluginUtils.onMethodCall(call, result, documentView);
                break;
        }
    }

    @Override
    public View getView() {
        return documentView;
    }

    @Override
    public void dispose() {
        methodChannel.setMethodCallHandler(null);
        for (Map.Entry<String, EventChannel> entry : mEventChannels.entrySet()) {
            // remove(key, value) only succeeds if this view is still the owner
            if (sEventChannelOwners.remove(entry.getKey(), this)) {
                entry.getValue().setStreamHandler(null);
            }
        }
        mEventChannels.clear();
    }
}
