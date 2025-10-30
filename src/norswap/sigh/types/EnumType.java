package norswap.sigh.types;

import norswap.sigh.ast.EnumDeclarationNode;

public final class EnumType extends Type
{
    public final EnumDeclarationNode node;

    public EnumType (EnumDeclarationNode node) {
        this.node = node;
    }

    @Override public String name() {
        return node.name();
    }

    @Override public boolean equals (Object o) {
        return this == o || o instanceof EnumType && this.node == ((EnumType) o).node;
    }

    @Override public int hashCode () {
        return node.hashCode();
    }
}
