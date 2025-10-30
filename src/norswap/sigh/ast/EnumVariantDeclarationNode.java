package norswap.sigh.ast;

import norswap.autumn.positions.Span;

/** A declaration node representing one variant of an enum. */
public final class EnumVariantDeclarationNode extends DeclarationNode
{
    public final String name;
    public final EnumDeclarationNode parent;

    public EnumVariantDeclarationNode (Span span, String name, EnumDeclarationNode parent) {
        super(span);
        this.name = name;
        this.parent = parent;
    }

    @Override public String name () {
        return name;
    }

    @Override public String contents () {
        return "enum variant " + name;
    }

    @Override public String declaredThing () {
        return "enum variant";
    }
}
