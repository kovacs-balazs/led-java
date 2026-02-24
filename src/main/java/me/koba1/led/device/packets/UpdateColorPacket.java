package me.koba1.led.device.packets;

import io.netty.buffer.ByteBuf;
import me.koba1.led.model.colors.KobaOutputColor;

import java.nio.ByteBuffer;
import java.util.HashMap;
import java.util.Map;

public class UpdateColorPacket extends Packet {
    @Override
    public byte getPacketId() {
        return PacketType.UPDATE_COLORS.getId();
    }

    //        strip id      led id      color
    private final Map<Integer, Map<Integer, Integer>> colorData;

    public UpdateColorPacket(Map<Integer, KobaOutputColor> colorData) {
        Map<Integer, Map<Integer, Integer>> intColors = new HashMap<>();
        for (Map.Entry<Integer, KobaOutputColor> entry : colorData.entrySet()) {
            intColors.put(entry.getKey(), entry.getValue().getIntegerColors());
        }
        this.colorData = intColors;
    }

    @Override
    protected byte[] getPayload() {
        int byteCount = 1; // ledstrip darabszám
        for (Map.Entry<Integer, Map<Integer, Integer>> ledStripColors : this.colorData.entrySet()) {
            byteCount += 1 + 2 + ledStripColors.getValue().size() * 6; // id + color darabszám + colors (pixel short2 + color int4)
        }

        ByteBuffer buffer = ByteBuffer.allocate(byteCount);
        buffer.put((byte) this.colorData.size());

        // id, color size, color
        for (Map.Entry<Integer, Map<Integer, Integer>> ledStrip : this.colorData.entrySet()) {
            buffer.put(ledStrip.getKey().byteValue()); // id
            // color length
            buffer.putShort((short) ledStrip.getValue().size());

            for (Map.Entry<Integer, Integer> color : ledStrip.getValue().entrySet()) {
                buffer.putShort(color.getKey().shortValue());
                buffer.putInt(color.getValue());
            }
        }
        return buffer.array();
    }
}
