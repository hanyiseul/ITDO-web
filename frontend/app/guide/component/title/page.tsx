import GuideBox from "@/shared/components/guideBox/GuideBox"
import Title from "@/shared/components/Title/Title"

const basicCode = `<Title title="Selected work" />`

const descCode = `<Title title="Selected work" desc="01 — works" />`

const descPathCode = `<Title title="Selected work" desc="01 — works" descPath="ls ./works → 04 items" />`

const page = () => {
  return (
    <div className="content">
      <Title
        title="Title"
        desc="섹션 제목과 위쪽 설명을 표시합니다."
      />

      <GuideBox
        title="기본"
        code={basicCode}
        collapsible
      >
        <Title title="Selected work" />
      </GuideBox>

      <GuideBox
        title="설명"
        code={descCode}
        collapsible
      >
        <Title title="Selected work" desc="01 — works" />
      </GuideBox>

      <GuideBox
        title="설명과 경로"
        desc="descPath는 desc가 있을 때만 표시됩니다."
        code={descPathCode}
        collapsible
      >
        <Title title="Selected work" desc="01 — works" descPath="ls ./works → 04 items" />
      </GuideBox>
    </div>
  )
}
export default page
