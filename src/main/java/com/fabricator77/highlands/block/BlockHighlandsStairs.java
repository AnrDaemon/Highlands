package com.fabricator77.highlands.block;

import net.minecraft.block.Block;
import net.minecraft.block.BlockStairs;

import com.fabricator77.highlands.Highlands;

public class BlockHighlandsStairs extends BlockStairs {

    public BlockHighlandsStairs(Block modelBlock, int meta) {
        super(modelBlock, meta);
        this.setCreativeTab(Highlands.tabHighlands);
    }
}
