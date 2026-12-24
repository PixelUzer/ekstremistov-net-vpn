package ru.ruflow.v2raytun.core

import ru.ruflow.v2raytun.model.ServerStatus
import ru.ruflow.v2raytun.model.VpnProtocol
import ru.ruflow.v2raytun.model.VpnServer

/**
 * Built-in non-experimental Telegram-only bypass profile (LTE/5G TgOnly).
 * Routes ONLY Telegram traffic through this VLESS Reality node while all other
 * sites and apps stay direct over the normal connection.
 */
object TelegramOnlyServer {

    const val SERVER_ID = "builtin-tg-only-lte"
    const val GROUP_ID = "builtin-tg-only"
    const val DISPLAY_NAME = "🇪🇺 LTE/5G TgOnly · Только Telegram"
    const val DEFAULT_RETURN_CHECK_MINUTES = 5

    const val NOTICE_TEXT =
        "Сервер предназначен только для доступа в Telegram. " +
            "Остальные сайты, сервисы и приложения идут напрямую без VPN."

    const val RAW_URI =
        "vless://4054fdc2-ee80-4419-8a8e-d937df4719e2@78.159.250.199:443?security=reality&encryption=none&flow=xtls-rprx-vision&sni=free.nalumi.site&fp=firefox&pbk=drY21DHNOr6ezJLA2B10mzTExeJ9-gVBfTBNLwVBtWI#LTE/5G TgOnly Все операторы 🇪🇺%20t.me%2Frjsxrd"

    fun isTgOnlyServer(server: VpnServer?): Boolean =
        server != null && server.id == SERVER_ID

    fun isTgOnlyServerId(id: String?): Boolean =
        id == SERVER_ID

    fun buildServer(existing: VpnServer? = null): VpnServer {
        return VpnServer(
            id = SERVER_ID,
            name = DISPLAY_NAME,
            protocol = VpnProtocol.VLESS,
            host = "78.159.250.199",
            port = 443,
            rawUri = RAW_URI,
            subscriptionName = "Только Telegram",
            groupId = GROUP_ID,
            latencyMs = existing?.latencyMs,
            status = existing?.status ?: ServerStatus.UNTESTED,
            telegramOk = existing?.telegramOk,
            googleOk = null
        )
    }
}
