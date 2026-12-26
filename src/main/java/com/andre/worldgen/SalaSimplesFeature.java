package com.andre.worldgen;

import com.andre.core.SalaSimples;
import com.mojang.serialization.MapCodec;
import net.minecraft.core.BlockPos;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.WorldGenLevel;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.chunk.ChunkGenerator;
import net.minecraft.world.level.levelgen.feature.Feature;

// implementa feature que diz ao minecraft: essa classe sabe gerar algo no mundo
public class SalaSimplesFeature implements Feature {
    //instancia unica ja que a feature nao guarda estado interno
    public static final SalaSimplesFeature INSTANCE = new SalaSimplesFeature();

    //MapCodec.unit(...) diz pra nao esperar parametros extras no arquivo, só devolver sempre INSTANCE
    public static final MapCodec<SalaSimplesFeature> CODEC = MapCodec.unit(INSTANCE);

    //metodo de Feature, obrigatório
    // o minecraft chama quando precisa saber qual codec para serializar/identificar a feature
    @Override
    public MapCodec<? extends Feature> codec() {
        return CODEC;
    }

    // metodo de Feature, obrigatório
    /*
    * É chamado pelo gerador de mundos (ou o comando /place) pra construir blocos, faz um bloco simples de pedra
    * @param level acesso ao mundo durante a geração
    * @param chunkGenerator gerador de bioma/dimensão
    * @param random gerador de numeros pseudo-aleatórios atrelados a seed do mundo
    * @param origin coordenada inicial (x, y, z) onde o jogo decidiu colocar a estrutura
    * */
    @Override
    public boolean place(WorldGenLevel level, ChunkGenerator chunkGenerator, RandomSource random, BlockPos origin) {
        // objeto da classe SalaSimples, normal sem Minecraft
        SalaSimples sala = new SalaSimples(7,5,7);

        //BlockPos é imutável no jogo, se fizer new BlockPos(...) dentro do loop,
        //ia alocar 245 objetos na memoria a cada sala gerada...
        //MutableBlocksPos permite reutilizar o mesmo objeto só mudando os valores de x, y e z
        BlockPos.MutableBlockPos cursor = new BlockPos.MutableBlockPos();

        //percorre a sala 3D (largura x altura x profundidade)
        for(int x = 0; x < sala.width(); x++){
            for(int y = 0; y < sala.height(); y++){
                for(int z = 0; z < sala.depth(); z++){
                    //atualiza cursor pra posicao real do mundo, somando o deslocamento a origem
                    cursor.set(origin.getX() + x, origin.getY() + y, origin.getZ() + z);

                    //pergunta ao objeto de SalaSimples se a cordenada local é parede ou interior
                    if(sala.parede(x,y,z))
                        // defaultBlockState() pega o estado padrão do bloco (sem rotação/variante especial).
                        // A flag '2' manda atualizar o bloco para o cliente visualizar, mas sem disparar
                        // atualizações de física/vizinhos (o que economiza muito processamento na geração).
                        level.setBlock(cursor, Blocks.STONE_BRICKS.defaultBlockState(), 2);
                    else
                        level.setBlock(cursor, Blocks.AIR.defaultBlockState(), 2);
                }
            }
        }
        // diz que conseguiu gerar com sucesso
        return true;
    }
}
