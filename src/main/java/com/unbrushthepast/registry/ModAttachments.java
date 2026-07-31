package com.unbrushthepast.registry;

import com.unbrushthepast.UnBrushThePast;
import com.unbrushthepast.archive.RelicArchive;

import net.neoforged.neoforge.attachment.AttachmentType;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.neoforged.neoforge.registries.NeoForgeRegistries;

import java.util.function.Supplier;

public class ModAttachments {

    public static final DeferredRegister<AttachmentType<?>> ATTACHMENTS =
            DeferredRegister.create(
                    NeoForgeRegistries.Keys.ATTACHMENT_TYPES,
                    UnBrushThePast.MOD_ID
            );

    public static final Supplier<AttachmentType<RelicArchive>> RELIC_ARCHIVE =
            ATTACHMENTS.register(
                    "relic_archive",
                    () -> AttachmentType.builder(() -> new RelicArchive())
                            .serialize(RelicArchive.CODEC)
                            .copyOnDeath()
                            .build()
            );
}