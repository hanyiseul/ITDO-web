import GuideBox from "@/shared/components/guideBox/GuideBox"
import LinkButton from "@/shared/components/LinkButton/LinkButton"
import Title from "@/shared/components/Title/Title"

const sizeCode = `<LinkButton href="/guide" text="Small" size="sm" />
<LinkButton href="/guide" text="Medium" />
<LinkButton href="/guide" text="Large" size="lg" />`

const variantsCode = `<LinkButton href="/guide" text="Primary" />
<LinkButton href="/guide" text="Secondary" variant="secondary" />
<LinkButton href="/guide" text="Ghost" variant="ghost" />
<LinkButton href="/guide" text="Outline" variant="outline" />
<LinkButton href="/guide" text="Danger" variant="danger" />
<LinkButton href="/guide" text="Light" variant="light" />`

const iconCode = `<LinkButton href="/guide" text="추가하기" icon="plus" />
<LinkButton href="/guide" text="설정하기" variant="secondary" icon="setting" />
<LinkButton href="/guide" text="공유하기" variant="outline" icon="share" />`

const floatingCode = `<LinkButton href="/contact" text="floating" variant="light" floating />`

const page = () => {
  return (
    <div className="content">
      <Title
        title="LinkButton"
        desc="버튼 모양의 링크입니다. 페이지를 이동할 때 사용합니다."
      />

      <GuideBox
        title="Size"
        code={sizeCode}
        collapsible
      >
        <LinkButton href="/guide" text="Small" size="sm" />
        <LinkButton href="/guide" text="Medium" />
        <LinkButton href="/guide" text="Large" size="lg" />
      </GuideBox>

      <GuideBox
        title="Variants"
        code={variantsCode}
        collapsible
      >
        <LinkButton href="/guide" text="Primary" />
        <LinkButton href="/guide" text="Secondary" variant="secondary" />
        <LinkButton href="/guide" text="Ghost" variant="ghost" />
        <LinkButton href="/guide" text="Outline" variant="outline" />
        <LinkButton href="/guide" text="Danger" variant="danger" />
        <LinkButton href="/guide" text="Light" variant="light" />
      </GuideBox>

      <GuideBox
        title="Icon Only"
        desc="icon은 아이콘만 표시합니다."
        code={iconCode}
        collapsible
      >
        <LinkButton href="/guide" text="추가하기" icon="plus" />
        <LinkButton href="/guide" text="설정하기" variant="secondary" icon="setting" />
        <LinkButton href="/guide" text="공유하기" variant="outline" icon="share" />
      </GuideBox>

      <GuideBox
        title="Floating"
        desc="화면 오른쪽 아래에 고정됩니다. 여기서는 상자 안에 표시합니다."
        code={floatingCode}
        collapsible
      >
        <div className="floatingSample">
          <LinkButton href="/contact" text="floating" variant="light" floating />
        </div>
      </GuideBox>
    </div>
  )
}
export default page
