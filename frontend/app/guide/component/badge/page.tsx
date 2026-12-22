import Badge from "@/shared/components/Badge/Badge"
import GuideBox from "@/shared/components/guideBox/GuideBox"
import Title from "@/shared/components/Title/Title"

const tagCode = `<Badge desc="Next.js" type="secondary" />
<Badge desc="React" type="secondary" />
<Badge desc="TypeScript" type="secondary" />`

const typeCode = `<Badge desc="primary" type="primary" />
<Badge desc="secondary" type="secondary" />
<Badge desc="white" type="white" />
<Badge desc="success" type="success" />
<Badge desc="warning" type="warning" />
<Badge desc="error" type="error" />`

const page = () => {
  return (
    <div className="content">
      <Title
        title="Badge"
        desc="기술 이름이나 상태를 짧게 표시합니다."
      />

      <GuideBox
        title="기술 태그"
        code={tagCode}
        collapsible
      >
        <Badge desc="Next.js" type="secondary" />
        <Badge desc="React" type="secondary" />
        <Badge desc="TypeScript" type="secondary" />
      </GuideBox>

      <GuideBox
        title="Type"
        desc="시안에는 secondary 모양만 있습니다. 나머지는 상태를 표시할 때 씁니다."
        code={typeCode}
        collapsible
      >
        <Badge desc="primary" type="primary" />
        <Badge desc="secondary" type="secondary" />
        <Badge desc="white" type="white" />
        <Badge desc="success" type="success" />
        <Badge desc="warning" type="warning" />
        <Badge desc="error" type="error" />
      </GuideBox>
    </div>
  )
}
export default page
