package ru.ruflow.v2raytun.core

import ru.ruflow.v2raytun.model.ConfigGroup
import ru.ruflow.v2raytun.model.VpnServer

/**
 * Built-in experimental free community VPN servers.
 * Keep this list in one place so servers can be swapped easily in future updates.
 */
object ExperimentalFreeServers {

    const val FREE_GROUP_ID = "experimental-free-servers"
    const val FREE_GROUP_NAME = "Бесплатные серверы (эксперим.)"
    const val MAX_PING_MS = 4000

    const val DISCLAIMER_TEXT =
        "Внимание: происхождение и надёжность этих бесплатных серверов неизвестны. " +
            "Нет никаких гарантий безопасности ваших данных, конфиденциальности, стабильности работы и хорошей скорости. " +
            "Используйте на свой страх и риск."

    // Replace URIs in this list whenever updating the built-in free servers pool:
    val RAW_URIS: List<String> = listOf(
        "vless://2572194e-39b2-4c45-a0a5-a29d3fb4c722@ad9b92x.pl4.fernpath.top:443?security=reality&sni=ad9b92x.pl4.fernpath.top&fp=firefox&pbk=U4KImCJ38rfcb5KnL4dTGstVuAtXcfek2SoMUn6mmyU&sid=dfc038354e83b80e&type=xhttp&path=/ae6ebfd243fc&mode=auto&packetEncoding=xudp&encryption=none#%F0%9F%8C%80%20CYBERPORTAL%20%7C%20White%20Keys%20%23657%20t.me%2Frjsxrd",
        "vless://1b60a0a8-1e24-491e-9445-038a790721af@74ec5bt.fi12.velloran.shop:443?type=tcp&security=reality&encryption=none&flow=xtls-rprx-vision&sni=74ec5bt.fi12.velloran.shop&fp=firefox&pbk=nZ07JArxC2UdP0Ecu_UbTapRIF_ACy_xCs_XdCZyW3w&sid=ac53ca56e7a14902#%F0%9F%87%AB%F0%9F%87%AE%20Finland%2C%20Helsinki%20%7C%20%5BBL%5D",
        "vmess://eyJhZGQiOiJndWFud2FuZy5hd3Nuby5jb20iLCJhaWQiOiIwIiwiYWxwbiI6IiIsImZwIjoiIiwiaG9zdCI6Imd1YW53YW5nLmF3c25vLmNvbSIsImlkIjoiNmE4OWEyMTUtMjJiZi00YmQ3LTk2NDItYjk1YjJlMDk1ODNhIiwiaW5zZWN1cmUiOiIwIiwibmV0Ijoid3MiLCJwYXRoIjoiL2hscy9jY3R2NXBoZC5tM3U4IiwicGNzIjoiIiwicG9ydCI6IjQ0MyIsInBzIjoiW09wZW5SYXldIPCfjJBYWC01NCIsInNjeSI6ImF1dG8iLCJzbmkiOiIiLCJ0bHMiOiJ0bHMiLCJ0eXBlIjoibm9uZSIsInYiOiIyIiwidmNuIjoiIn0=#%F0%9F%87%BA%F0%9F%87%B8%20%5BVM%5D%20%D0%A1%D0%A8%D0%90%20%23180%20%7C%20%D0%A0%D0%BE%D1%81%D0%A2%D1%83%D0%BD%D0%BD%D0%B5%D0%BB%D1%8C%20t.me%2Frjsxrd",
        "vless://8344360f-0349-4784-a19f-33fd92e89389@sync.2ml.bid:443?encryption=none&insecure=0&security=tls&serviceName=v3-direct&sni=sync.2ml.bid&type=grpc&fp=ios#%F0%9F%87%BA%F0%9F%87%B8%20United%20States%20%7C%20TG%3A%20%40HardVpn_robot%20t.me%2Frjsxrd",
        "vless://55bd4521-3f45-4749-9855-6f37d0140984@c624e4g.de22.hopnode.icu:443?type=grpc&security=reality&fp=firefox&pbk=qZIL43kCkh-WichXervj5xEtf9lvA6b3h_QnEajANAg&sid=c65dcdc7948e0259&sni=c624e4g.de22.hopnode.icu&mode=gun&serviceName=475640fa45ba#🇩🇪 Join+Telegram:@SolVPN 🇩🇪%20t.me%2Frjsxrd",
        "vless://2572194e-39b2-4c45-a0a5-a29d3fb4c722@ad9b92x.pl4.fernpath.top:443?type=xhttp&security=reality&fp=firefox&pbk=U4KImCJ38rfcb5KnL4dTGstVuAtXcfek2SoMUn6mmyU&sid=dfc038354e83b80e&sni=ad9b92x.pl4.fernpath.top&path=%2Fae6ebfd243fc&mode=auto&encryption=none#%F0%9F%87%B9%F0%9F%87%B7%20%5BVL%5D%20%D0%A2%D1%83%D1%80%D1%86%D0%B8%D1%8F%20%234459%20%7C%20%D0%A0%D0%BE%D1%81%D0%A2%D1%83%D0%BD%D0%BD%D0%B5%D0%BB%D1%8C%20t.me%2Frjsxrd",
        "vless://8344360f-0349-4784-a19f-33fd92e89389@sync.2ml.bid:443?encryption=none&type=grpc&security=tls&sni=sync.2ml.bid&fp=chrome&alpn=h2%2Chttp%2F1.1&serviceName=v3-direct#%F0%9F%87%BA%F0%9F%87%B8%20United%20States%20%7C%20TG%3A%20%40HardVpn_robot%20t.me%2Frjsxrd",
        "vless://55bd4521-3f45-4749-9855-6f37d0140984@33999at.de22.hopnode.icu:443?security=reality&sni=33999at.de22.hopnode.icu&fp=chrome&pbk=HTvcrX7gBbvxwZ_0Ok-P8fB_3tYJI_AxdnLi6qzpW2Q&sid=217d9020b82aa769&type=tcp&flow=xtls-rprx-vision&packetEncoding=xudp&encryption=none#%F0%9F%8C%80%20CYBERPORTAL%20%7C%20White%20Keys%20%23463%20t.me%2Frjsxrd",
        "vless://2572194e-39b2-4c45-a0a5-a29d3fb4c722@3642abt.pl4.fernpath.top:443?type=tcp&security=reality&fp=firefox&pbk=oazeMWo_lIaz0vLo2S6it1rBCangfIW6Rw3c3O-LAAo&sid=1fd40b10222db7e5&sni=3642abt.pl4.fernpath.top&encryption=none#%F0%9F%87%B2%F0%9F%87%BD%20%5BVL%5D%20%D0%9C%D0%B5%D0%BA%D1%81%D0%B8%D0%BA%D0%B0%20%234870%20%7C%20%D0%A0%D0%BE%D1%81%D0%A2%D1%83%D0%BD%D0%BD%D0%B5%D0%BB%D1%8C%20t.me%2Frjsxrd"
    )

    fun buildGroup(): ConfigGroup = ConfigGroup(
        id = FREE_GROUP_ID,
        name = FREE_GROUP_NAME,
        isSubscription = false,
        announceText = DISCLAIMER_TEXT,
        lastUpdatedMillis = System.currentTimeMillis()
    )

    fun buildServers(existingList: List<VpnServer> = emptyList()): List<VpnServer> {
        val existingByKey = existingList
            .filter { it.groupId == FREE_GROUP_ID }
            .associateBy { SubscriptionParser.canonicalEndpointKey(it.rawUri) }

        return SubscriptionParser.parseSubscriptionPayload(
            rawText = RAW_URIS.joinToString("\n"),
            subscriptionName = FREE_GROUP_NAME,
            groupId = FREE_GROUP_ID
        ).mapIndexed { idx, parsed ->
            val key = SubscriptionParser.canonicalEndpointKey(parsed.rawUri)
            val prev = existingByKey[key]
            if (prev != null) {
                parsed.copy(
                    id = prev.id,
                    latencyMs = prev.latencyMs,
                    status = prev.status,
                    telegramOk = prev.telegramOk,
                    googleOk = prev.googleOk
                )
            } else {
                parsed.copy(id = "exp-free-${idx + 1}-${key.hashCode().toUInt()}")
            }
        }
    }
}
