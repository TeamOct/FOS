package fos.graphics.g3d;

import arc.Core;
import arc.graphics.Color;
import arc.graphics.GL20;
import arc.graphics.Mesh;
import arc.graphics.VertexAttribute;
import arc.math.geom.Vec3;
import arc.struct.Seq;

public class FOSMeshBuilder {
    protected static final boolean packNormals = Core.gl30 != null && (Core.app.isMobile() || Core.graphics.getGLVersion().atLeast(3, 3));
    protected static volatile float[] tmpHeights = new float[14580];

    protected static Mesh begin(int vertices, int indices, boolean normal, boolean emissive, boolean color){
        Seq<VertexAttribute> attributes = Seq.with(
                VertexAttribute.position3
        );

        if(normal){
            //only GL30 supports GL_INT_2_10_10_10_REV
            attributes.add(packNormals ? VertexAttribute.packedNormal : VertexAttribute.normal);
        }

        if(color){
            attributes.add(VertexAttribute.color);
        }

        if(emissive){
            attributes.add(new VertexAttribute(4, GL20.GL_UNSIGNED_BYTE, true, "a_emissive"));
        }

        Mesh mesh = new Mesh(true, vertices, indices, attributes.toArray(VertexAttribute.class));

        mesh.getVerticesBuffer().limit(mesh.getVerticesBuffer().capacity());
        mesh.getVerticesBuffer().position(0);

        if(indices > 0){
            mesh.getIndicesBuffer().limit(mesh.getIndicesBuffer().capacity());
            mesh.getIndicesBuffer().position(0);
        }

        return mesh;
    }

    protected static void vert(Mesh mesh, float[] floats, float x, float y, float z, Vec3 normal, float color, float emissive){
        floats[0] = x;
        floats[1] = y;
        floats[2] = z;

        if(packNormals){
            floats[3] = packNormals(normal.x, normal.y, normal.z);

            floats[4] = color;
            if(floats.length > 5) floats[5] = emissive;
        }else{
            floats[3] = normal.x;
            floats[4] = normal.y;
            floats[5] = normal.z;

            floats[6] = color;
            if(floats.length > 7) floats[7] = emissive;
        }

        mesh.getVerticesBuffer().put(floats);
    }

    protected static float packNormals(float x, float y, float z){
        int xs = x < -1f/512f ? 1 : 0;
        int ys = y < -1f/512f ? 1 : 0;
        int zs = z < -1f/512f ? 1 : 0;

        int vi =
        zs << 29 | ((int)(z * 511 + (zs << 9)) & 511) << 20 |
        ys << 19 | ((int)(y * 511 + (ys << 9)) & 511) << 10 |
        xs << 9  | ((int)(x * 511 + (xs << 9)) & 511);
        return Float.intBitsToFloat(vi);
    }

    protected static Mesh end(Mesh mesh){
        mesh.getVerticesBuffer().limit(mesh.getVerticesBuffer().position());
        if(mesh.getNumIndices() > 0){
            mesh.getIndicesBuffer().limit(mesh.getIndicesBuffer().position());
        }

        return mesh;
    }

    public static Mesh buildCube(float size, Color color){
        Mesh mesh = begin(24, 36, true, false, true);

        float h = size / 2f;
        float col = color.toFloatBits();
        float[] floats = new float[3 + (packNormals ? 1 : 3) + 1];
        Vec3 nor = new Vec3();

        float[][][] faces = {
                {{-h, -h,  h}, { h, -h,  h}, { h,  h,  h}, {-h,  h,  h}},
                {{ h, -h, -h}, {-h, -h, -h}, {-h,  h, -h}, { h,  h, -h}},
                {{ h, -h,  h}, { h, -h, -h}, { h,  h, -h}, { h,  h,  h}},
                {{-h, -h, -h}, {-h, -h,  h}, {-h,  h,  h}, {-h,  h, -h}},
                {{-h,  h,  h}, { h,  h,  h}, { h,  h, -h}, {-h,  h, -h}},
                {{-h, -h, -h}, { h, -h, -h}, { h, -h,  h}, {-h, -h,  h}}
        };

        float[][] normals = {
                { 0,  0,  1},
                { 0,  0, -1},
                { 1,  0,  0},
                {-1,  0,  0},
                { 0,  1,  0},
                { 0, -1,  0}
        };

        short[] indices = new short[36];
        int idx = 0;

        for(int i = 0; i < 6; i++){
            nor.set(normals[i][0], normals[i][1], normals[i][2]);
            float[][] face = faces[i];

            for(int v = 0; v < 4; v++){
                vert(mesh, floats, face[v][0], face[v][1], face[v][2], nor, col, 0f);
            }

            short base = (short)(i * 4);
            indices[idx++] = base;
            indices[idx++] = (short)(base + 1);
            indices[idx++] = (short)(base + 2);
            indices[idx++] = base;
            indices[idx++] = (short)(base + 2);
            indices[idx++] = (short)(base + 3);
        }

        mesh.getIndicesBuffer().put(indices);

        return end(mesh);
    }

}
